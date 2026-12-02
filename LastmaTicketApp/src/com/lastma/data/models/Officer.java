package com.lastma.data.models;

import lombok.Data;

@Data
public class Officer {
    private String id;
    private String officerName;
    private String officerNumber;
    private boolean active;
}
