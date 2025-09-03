package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.BloodGroupStats;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.CPatientInfo;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.IPatientInfo;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Appointment;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Patient;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository.PatientRepository;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;


    @Test
    public void testGetAllPatientInfo(){
        List<Patient> listPatient = patientRepository.getAllPatientsWithAppointments();
        for(var p : listPatient){
            System.out.println(p);
        }
    }



    @Test
    public void testPatient(){
        List<CPatientInfo> listOfPatient = patientRepository.getAllPatientInfoConcrete();
        for(CPatientInfo p : listOfPatient){
            System.out.println(p);
        }

    }

    @Test
    public void testBloodGroupStats(){
        List<BloodGroupStats> bloodGroupStats = patientRepository.getBloodGroupStats();
        for(BloodGroupStats bs : bloodGroupStats){
            System.out.println(bs);
        }
    }

    @Test
    public void testUpdatePatientNameWithId(){
        int rowsChanged = patientRepository.updatePatientNameWithId("Yodalikestosleep",3l);
        System.out.println(rowsChanged);
    }


    @Test
    public void testPatientService(){
        patientService.testPatientTransaction();
    }

    @Test
    public void testDeletePatient(){
        patientService.deletePatient(2L);
    }
    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment
                .builder()
                .reason("Test Reason")
                .appointmentTime(LocalDateTime.of(2026,7,1,10,0))
                .build();
        Long patientId = 7L;
        Long DoctorId = 3L;
        var savedAppointment = patientService.createNewAppointment(appointment,patientId,DoctorId);
        System.out.println(savedAppointment);


    }
}
