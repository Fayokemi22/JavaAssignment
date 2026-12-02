package com.lastma.dtos.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class UpdateTicketResponseDto {

    private String id;
    private String ticketNumber;
    private String vehicleId;
    private String offenceId;
    private String officerId;
    private LocalDateTime incidentDateTime;
    private String location;
    private String description;
    private BigDecimal assessedFine;
    private String status;
    private LocalDateTime issuedAt;
}
