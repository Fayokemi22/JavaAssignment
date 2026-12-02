package org.project.pharmacy.dtos.response;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ItemExpiryDateResponseDto {
    private String itemId;
    private String name;
    private float price;
    private LocalDateTime expiryDate;
    private int quantity;
}
