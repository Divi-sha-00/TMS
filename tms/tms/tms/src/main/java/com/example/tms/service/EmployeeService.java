package com.example.tms.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.tms.entity.Employee;
import com.example.tms.entity.EmployeeProject;
import com.example.tms.entity.Project;
import com.example.tms.repo.EmployeeProjectRepository;
import com.example.tms.repo.EmployeeRepository;

@Service
public class EmployeeService {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
 
    @Autowired 
    private EmployeeRepository employeeRepository;
    @Autowired 
    private EmployeeProjectRepository employeeProjectRepository;
 
    public List<Project> getProjectsByEmployee(Long empId) {
logger.info("Fetching projects for employee with ID: {}", empId);
        List<Project> projects = employeeProjectRepository.findAll().stream()
            .filter(map -> map.getEmployee().getId().equals(empId))
            .map(EmployeeProject::getProject)
            .collect(Collectors.toList());
        logger.debug("Found {} projects for employee {}", projects.size(), empId);
        return projects;
    }
 
    public List<Employee> getEmployeesUnderManager(Long managerId) {
logger.info("Fetching employees under manager with ID: {}", managerId);
        List<Employee> employees = employeeRepository.findAll().stream()
            .filter(emp -> emp.getManager() != null && emp.getManager().getId().equals(managerId))
            .collect(Collectors.toList());
        logger.debug("Found {} employees under manager {}", employees.size(), managerId);
        return employees;
    }
}