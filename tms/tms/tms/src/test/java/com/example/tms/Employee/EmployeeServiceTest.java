package com.example.tms.Employee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.tms.entity.Employee;
import com.example.tms.entity.EmployeeProject;
import com.example.tms.entity.Project;
import com.example.tms.repo.EmployeeProjectRepository;
import com.example.tms.repo.EmployeeRepository;
import com.example.tms.service.EmployeeService;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
 
    @Mock
    private EmployeeRepository employeeRepository;
 
    @Mock
    private EmployeeProjectRepository employeeProjectRepository;
 
    @InjectMocks
    private EmployeeService employeeService;
 
    @Test
    public void testGetProjectsByEmployee() {
        Long empId = 1L;
        Employee emp = new Employee();
        emp.setId(empId);
 
        Project p1 = new Project(); p1.setDescription("Project A");
        Project p2 = new Project(); p2.setDescription("Project B");
 
        EmployeeProject ep1 = new EmployeeProject(); ep1.setEmployee(emp); ep1.setProject(p1);
        EmployeeProject ep2 = new EmployeeProject(); ep2.setEmployee(emp); ep2.setProject(p2);
 
        when(employeeProjectRepository.findAll()).thenReturn(List.of(ep1, ep2));
 
        List<Project> projects = employeeService.getProjectsByEmployee(empId);
 
        assertEquals(2, projects.size());
    }
 
    @Test
    public void testGetEmployeesUnderManager() {
        Long managerId = 1L;
        Employee manager = new Employee(); manager.setId(managerId);
 
        Employee emp1 = new Employee(); emp1.setId(2L); emp1.setManager(manager);
        Employee emp2 = new Employee(); emp2.setId(3L); emp2.setManager(manager);
 
        when(employeeRepository.findAll()).thenReturn(List.of(emp1, emp2));
 
        List<Employee> result = employeeService.getEmployeesUnderManager(managerId);
 
        assertEquals(2, result.size());
        assertEquals(managerId, result.get(0).getManager().getId());
    }
}