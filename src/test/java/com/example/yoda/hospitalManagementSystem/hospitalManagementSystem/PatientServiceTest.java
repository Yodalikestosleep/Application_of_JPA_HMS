package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.BloodGroupStats;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.CPatientInfo;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.IPatientInfo;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Patient;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;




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
}
