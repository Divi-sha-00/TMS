package com.example.tms.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.tms.entity.Timesheet;
import com.example.tms.service.TimesheetService;


@RestController
@RequestMapping("/timesheet")
public class TimesheetController {
    private static final Logger logger = LoggerFactory.getLogger(TimesheetController.class);
 
    @Autowired 
    private TimesheetService timesheetService;
 
    @PostMapping("/submit")
    public ResponseEntity<Timesheet> submit(@RequestBody Timesheet t) {
logger.info("Received request to submit timesheet");
        return ResponseEntity.ok(timesheetService.submitTimesheet(t));
    }
 
    @PostMapping("/approve/{id}/manager/{managerId}")
    public ResponseEntity<Timesheet> approve(@PathVariable Long id, @PathVariable Long managerId) {
logger.info("Received request to approve timesheet ID: {} by manager ID: {}", id, managerId);
        return ResponseEntity.ok(timesheetService.approveTimesheet(id, managerId));
    }
 
    @PostMapping("/reject/{id}/manager/{managerId}")
    public ResponseEntity<Timesheet> reject(@PathVariable Long id, @PathVariable Long managerId, @RequestParam String remarks) {
logger.info("Received request to reject timesheet ID: {} by manager ID: {} with remarks: {}", id, managerId, remarks);
        return ResponseEntity.ok(timesheetService.rejectTimesheet(id, managerId, remarks));
    }
}