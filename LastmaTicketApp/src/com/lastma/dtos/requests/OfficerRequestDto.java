package com.lastma.dtos.requests;

import lombok.Data;

@Data
public class OfficerRequestDto {
    private String officerName;
    private String officerNumber;
    private boolean active;
}
