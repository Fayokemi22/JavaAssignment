package org.project.pharmacy.data.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document
@Data
public class Customer {
    @Id
    private String customerId;
    private List<CartItem> cart;
    private List<Purchase> purchaseHistory;

}
