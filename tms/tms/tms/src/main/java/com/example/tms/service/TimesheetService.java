package com.example.tms.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tms.entity.Timesheet;
import com.example.tms.repo.TimesheetRepository;


@Service
public class TimesheetService {
    private static final Logger logger = LoggerFactory.getLogger(TimesheetService.class);
 
    @Autowired private 
    TimesheetRepository timesheetRepo;
   
 
    public Timesheet submitTimesheet(Timesheet t) {
logger.info("Submitting timesheet for employee ID: {}", t.getEmployee().getId());
        t.setStatus("PENDING");
Timesheet saved = timesheetRepo.save(t);
        logger.debug("Timesheet saved with ID: {}", saved.getId());
        return saved;
    }
 
    public Timesheet approveTimesheet(Long timesheetId, Long managerId) {
logger.info("Manager {} attempting to approve timesheet ID: {}", managerId, timesheetId);
        Timesheet t = timesheetRepo.findById(timesheetId).orElseThrow(() -> new RuntimeException("Timesheet not found"));
        if (!t.getEmployee().getManager().getId().equals(managerId)) {
            logger.warn("Unauthorized approval attempt by manager ID: {}", managerId);
            throw new RuntimeException("Not authorized");
        }
        t.setStatus("APPROVED");
logger.info("Timesheet ID: {} approved by manager ID: {}", timesheetId, managerId);
return timesheetRepo.save(t);
    }
 
    public Timesheet rejectTimesheet(Long timesheetId, Long managerId, String remarks) {
logger.info("Manager {} attempting to reject timesheet ID: {}", managerId, timesheetId);
        Timesheet t = timesheetRepo.findById(timesheetId).orElseThrow(() -> new RuntimeException("Timesheet not found"));
        if (!t.getEmployee().getManager().getId().equals(managerId)) {
            logger.warn("Unauthorized rejection attempt by manager ID: {}", managerId);
            throw new RuntimeException("Not authorized");
        }
        t.setStatus("REJECTED");
        t.setRemarks(remarks);
logger.info("Timesheet ID: {} rejected with remarks: {}", timesheetId, remarks);
return timesheetRepo.save(t);
    }
}