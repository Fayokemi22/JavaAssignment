package org.project.pharmacy.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document
public class Pharmacy {
    @Id
    private String pharmacyId;
    private String name;
    private String address;
    private List<Pharmacist> pharmacist;
    private Admin admin;
}
