package com.lastma.dtos.response;

import com.lastma.data.models.Vehicle;
import lombok.Data;

@Data
public class UpdateDriverResponseDTo {
    private String id;
    private String driverName;
    private String driverLicense;
    private String phoneNumber;
    private String email;
    private Vehicle vehicle;
    private String records;

}
