package com.lastma.data.models;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Payment {
    private String id;
    private String paymentReference;
    private BigDecimal amount;
    private LocalDateTime paymentDate;

}
