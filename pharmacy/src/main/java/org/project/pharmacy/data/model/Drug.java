package org.project.pharmacy.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
public class Drug {
    @Id
    public String drugId;
    public String drugType;
}
