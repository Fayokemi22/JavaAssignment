package org.project.pharmacy.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document
public class Request {
    @Id
    private String RequestId;
    private String itemName;
    private int quantity;
    private String status;
    private LocalDate date;
}
