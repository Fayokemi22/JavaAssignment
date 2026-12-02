package org.project.hospitalmanagementapp.dtos.response;

import lombok.Data;
import org.project.hospitalmanagementapp.data.model.*;

@Data
public class RegisterResponseDto {
    private String name;
    private String email;
    private String nurseId;
    private String gender;
    private String address;
    private Department department;


}
