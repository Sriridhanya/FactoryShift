package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.model.AttendanceRecord;

@Repository
public interface AttendanceLogRepository extends JpaRepository<AttendanceLog,Long> {

    
} 
    