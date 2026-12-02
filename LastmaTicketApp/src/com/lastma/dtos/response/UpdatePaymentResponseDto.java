package com.lastma.dtos.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class UpdatePaymentResponseDto {
private String id;
private String paymentReference;
private BigDecimal amount;
private LocalDateTime paymentDate;
}
