package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.service;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Appointment;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Doctor;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Patient;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository.AppointmentRepository;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository.DoctorRepository;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;


    }

