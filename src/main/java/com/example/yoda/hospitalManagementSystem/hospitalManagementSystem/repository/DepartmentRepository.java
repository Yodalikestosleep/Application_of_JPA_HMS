package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}