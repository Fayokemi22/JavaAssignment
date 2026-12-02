package org.project.pharmacy.dtos.request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateStockRequestDto {
    private String name;
    private float price;
    private LocalDateTime expiryDate;
    private int quantity;
}
