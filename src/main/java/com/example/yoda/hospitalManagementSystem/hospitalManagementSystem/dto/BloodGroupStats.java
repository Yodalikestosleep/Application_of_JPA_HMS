package com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.dto;

import com.example.yoda.hospitalManagementSystem.hospitalManagementSystem.entity.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {
    private final BloodGroupType bloodGroup;
    private final Long Count;

}
