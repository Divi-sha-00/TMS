package com.example.tms.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tms.entity.Activity;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
	
} 