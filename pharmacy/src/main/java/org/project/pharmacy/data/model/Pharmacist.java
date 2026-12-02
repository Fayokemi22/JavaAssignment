package org.project.pharmacy.data.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Pharmacist extends User {
    @Id
    private String pharmacistId;

}
