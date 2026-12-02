package com.lastma.data.models;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Driver {
    private String id;
    private String driverName;
    private String driverLicense;
    private String phoneNumber;
    private String email;
    private Vehicle vehicle;
    private String records;
}
