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
public class PatientService {


    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;

    @Transactional //This is making a persistence context so any query check in that data first before making any calls to database
    public void testPatientTransaction(){
        Patient p1 = patientRepository.findById(1L).orElseThrow(); //This will make a db call since the data is not present inside the persistence context
        //but the p2 wont make a db call since before making a call it will check the persistence context if the data already exist
        Patient p2 = patientRepository.findById(1L).orElseThrow();
        System.out.println(p1+" "+p2);
        System.out.println(p1==p2); //This will return true since inside PersistenceCOntext p1 and p2 are referring to the same object


    }

    @Transactional
    public void deletePatient(Long patientId){
        patientRepository.findById(patientId).orElseThrow();
        patientRepository.deleteById(patientId);
    }
    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long patientId, Long doctorId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointmentRepository.save(appointment); //this ensure the transition from transient to persistent state
        return appointment;
    }



}
