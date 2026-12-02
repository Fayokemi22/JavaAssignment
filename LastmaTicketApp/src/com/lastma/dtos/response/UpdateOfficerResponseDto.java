package com.lastma.dtos.response;

import lombok.Data;

@Data
public class UpdateOfficerResponseDto {

    private String id;
    private String officerName;
    private String officerNumber;
    private boolean active;
}
