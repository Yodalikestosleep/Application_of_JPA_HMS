package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}