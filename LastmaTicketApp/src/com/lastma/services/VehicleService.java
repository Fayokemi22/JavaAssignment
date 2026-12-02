package com.lastma.services;

import com.lastma.dtos.requests.UpdateVehicleRequestDto;
import com.lastma.dtos.requests.VehicleRequestDto;
import com.lastma.dtos.response.UpdateVehicleResponseDto;
import com.lastma.dtos.response.VehicleResponseDto;

public interface VehicleService {
    VehicleResponseDto registerVehicle(VehicleRequestDto request);

    UpdateVehicleResponseDto updateVehicle(UpdateVehicleRequestDto request, String id);

    VehicleResponseDto viewVehicle(String id);
}
