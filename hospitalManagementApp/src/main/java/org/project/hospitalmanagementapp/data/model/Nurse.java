package org.project.hospitalmanagementapp.data.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Enumeration;

@Data
@NoArgsConstructor
@Document
public class Nurse {
    @Id
    private String nurseId;
    private String name;
    private String email;
    private String address;
    private Gender gender;
    private Department department;
}
