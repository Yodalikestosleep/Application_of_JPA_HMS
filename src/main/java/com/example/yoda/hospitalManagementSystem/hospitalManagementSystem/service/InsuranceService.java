package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.service;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Insurance;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Patient;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository.InsuranceRepository;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final PatientRepository patientRepository;

    private final InsuranceRepository  insuranceRepository;

    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        return insurance;
    }

    @Transactional
    public Insurance updateInsuranceOfAPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        return insurance;
    }

    @Transactional
    public Patient deleteInsuranceOfAPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
        return patient;

    }


}
