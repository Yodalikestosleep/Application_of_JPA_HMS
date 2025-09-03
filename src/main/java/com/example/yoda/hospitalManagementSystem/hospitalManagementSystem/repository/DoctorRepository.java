package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}