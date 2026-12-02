package com.lastma.dtos.requests;

import com.lastma.data.models.Vehicle;
import lombok.Data;

@Data

public class DriverRequest {
    private String id;
    private String driverName;
    private String driverLicense;
    private String phoneNumber;
    private String email;
    private Vehicle vehicle;

}
