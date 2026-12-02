package org.project.pharmacy.data.model;

import lombok.Data;
import org.springframework.boot.convert.DataSizeUnit;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Data
@Document
public class Purchase {
    @Id

    private String purchaseId;
    private LocalDate date;
    private float totalAmount;
    private List<CartItem> items;

}
