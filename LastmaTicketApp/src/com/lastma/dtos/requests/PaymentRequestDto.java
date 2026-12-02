package com.lastma.dtos.requests;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class PaymentRequestDto {
   private String paymentReference;
   private BigDecimal amount;
   private LocalDateTime paymentDate;
}
