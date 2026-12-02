package com.lastma.dtos.response;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class UpdateOffenseResponseDto {
    private String id;
    private String code;
    private String name;
    private String description;
    private int penaltyPoints;
    private BigDecimal firstOffenceFine;
    private BigDecimal subsequentOffenceFine;
    private String additionalPenaltyDescription;
    private boolean active;
}
