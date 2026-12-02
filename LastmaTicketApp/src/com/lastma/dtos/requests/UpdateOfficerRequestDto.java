package com.lastma.dtos.requests;

import lombok.Data;

@Data
public class UpdateOfficerRequestDto {

    private String officerName;
    private String officerNumber;
    private boolean active;
}
