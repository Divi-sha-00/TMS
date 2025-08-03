package com.example.tms.Timesheet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.tms.entity.Employee;
import com.example.tms.entity.Timesheet;
import com.example.tms.repo.EmployeeRepository;
import com.example.tms.repo.TimesheetRepository;
import com.example.tms.service.TimesheetService;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class TimesheetServiceTest {
 
    @Mock
    private TimesheetRepository timesheetRepo;
 
    @Mock
    private EmployeeRepository employeeRepo;
 
    @InjectMocks
    private TimesheetService timesheetService;
 
    @Test
    public void testSubmitTimesheet() {
        Timesheet t = new Timesheet();
        t.setStatus(null);
 
when(timesheetRepo.save(any(Timesheet.class))).thenAnswer(i -> i.getArguments()[0]);
 
        Timesheet result = timesheetService.submitTimesheet(t);
 
        assertEquals("PENDING", result.getStatus());
    }
 
    @Test
    public void testApproveTimesheet_Authorized() {
        Long managerId = 1L;
        Long timesheetId = 10L;
 
        Employee manager = new Employee(); manager.setId(managerId);
        Employee emp = new Employee(); emp.setManager(manager);
 
        Timesheet t = new Timesheet(); t.setId(timesheetId); t.setEmployee(emp);
 
        when(timesheetRepo.findById(timesheetId)).thenReturn(Optional.of(t));
when(timesheetRepo.save(any())).thenReturn(t);
 
        Timesheet result = timesheetService.approveTimesheet(timesheetId, managerId);
 
        assertEquals("APPROVED", result.getStatus());
    }
 
    @Test
    public void testRejectTimesheet_Unauthorized() {
        Long managerId = 1L;
        Long timesheetId = 20L;
 
        Employee wrongManager = new Employee(); wrongManager.setId(2L);
        Employee emp = new Employee(); emp.setManager(wrongManager);
 
        Timesheet t = new Timesheet(); t.setId(timesheetId); t.setEmployee(emp);
 
        when(timesheetRepo.findById(timesheetId)).thenReturn(Optional.of(t));
 
        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            timesheetService.rejectTimesheet(timesheetId, managerId, "Reason");
        });
 
        assertEquals("Not authorized", ex.getMessage());
    }
}