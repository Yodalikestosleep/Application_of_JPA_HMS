package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.repository;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.BloodGroupStats;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.CPatientInfo;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.IPatientInfo;
import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
    List<Patient> findByEmailContaining(String d);



    @Query("SELECT p.id as id , p.name as name , p.email as email from Patient p")
    List<IPatientInfo> getAllPatientInfo();

    @Query("SELECT new com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.CPatientInfo(p.id , p.name  , p.email) " + "from Patient p")
    List<CPatientInfo> getAllPatientInfoConcrete();

    @Query("Select new com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto.BloodGroupStats(p.bloodGroup," +
            "Count(p)) from Patient p group by p.bloodGroup order by Count(p)" )
    List<BloodGroupStats> getBloodGroupStats();

    @Transactional
    @Modifying
    @Query("UPDATE Patient p set p.name = :name where p.id = :id")
    int updatePatientNameWithId(@Param("name") String name , @Param("id") Long id);

    @Query("SELECT p from Patient p LEFT JOIN FETCH p.appointmentSet")
    List<Patient> getAllPatientsWithAppointments();

}
