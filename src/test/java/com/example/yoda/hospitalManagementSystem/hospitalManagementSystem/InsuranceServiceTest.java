package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Insurance;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceServiceTest {
    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void testAssignInsuranceToPatient() {
        Insurance insurance = Insurance
                .builder()
                .policyNumber("REWREEQWWQdsadasEQWEWRWE")
                .provider("IDFCewqsadWQEasdaeqw2")
                .validUntil(LocalDate.of(2029,12,31))
                .build();
        var updatedInsurance = insuranceService.assignInsuranceToPatient(insurance,2L);
        System.out.println(updatedInsurance);

        var patient = insuranceService.deleteInsuranceOfAPatient(1L);
        System.out.println(patient);


    }


}
