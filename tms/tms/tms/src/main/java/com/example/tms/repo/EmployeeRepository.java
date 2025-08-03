package com.example.tms.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tms.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
}