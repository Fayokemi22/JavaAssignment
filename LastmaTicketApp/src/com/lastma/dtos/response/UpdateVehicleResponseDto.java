package com.lastma.dtos.response;

import lombok.Data;

@Data
public class UpdateVehicleResponseDto {
    private String id;
    private String plateNumber;
    private String make;
    private String color;
    private String model;
}
