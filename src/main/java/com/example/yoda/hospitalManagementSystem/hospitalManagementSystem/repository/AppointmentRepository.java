package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Appointment;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}