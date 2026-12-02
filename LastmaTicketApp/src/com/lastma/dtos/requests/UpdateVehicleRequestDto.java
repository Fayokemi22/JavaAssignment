package com.lastma.dtos.requests;

import lombok.Data;

@Data
public class UpdateVehicleRequestDto {
    private String plateNumber;
    private String make;
    private String color;
    private String model;
}
