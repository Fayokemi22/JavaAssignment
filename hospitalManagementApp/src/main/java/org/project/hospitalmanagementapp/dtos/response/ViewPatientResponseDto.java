package org.project.hospitalmanagementapp.dtos.response;

import lombok.Data;
import org.project.hospitalmanagementapp.data.model.Department;
import org.project.hospitalmanagementapp.data.model.Gender;

@Data
public class ViewPatientResponseDto {
    private String nurseId;
    private String name;
    private String email;
    private String address;
    private Gender gender;
    private Department department;
}
