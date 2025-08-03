package com.example.tms.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tms.entity.EmployeeProject;

public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject, Long> {
	
}
