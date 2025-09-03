package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Appointment;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentServiceTest {

    @Autowired
    private AppointmentService appointmentService;


}
