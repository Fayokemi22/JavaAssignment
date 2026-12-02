package org.project.pharmacy.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
@Data
@Document
public class Item {
    @Id
    private String itemId;
    private String name;
    private float price;
    private LocalDateTime expiryDate;
    private int quantity;
}

