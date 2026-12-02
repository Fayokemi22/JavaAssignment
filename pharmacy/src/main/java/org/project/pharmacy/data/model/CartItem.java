package org.project.pharmacy.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
public class CartItem {
    @Id
    private String itemId;
    private int quantity;
    private float subtotal;
}
