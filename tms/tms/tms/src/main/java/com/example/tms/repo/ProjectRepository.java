package com.example.tms.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tms.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
	
}

