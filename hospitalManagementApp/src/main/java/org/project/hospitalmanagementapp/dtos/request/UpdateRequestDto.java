package org.project.hospitalmanagementapp.dtos.request;

import lombok.Data;
import org.project.hospitalmanagementapp.data.model.Department;
import org.project.hospitalmanagementapp.data.model.Gender;

@Data
public class UpdateRequestDto {
    private String name;
    private String email;
    private String address;
    private Gender gender;
    private Department department;
}
