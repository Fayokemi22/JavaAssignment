package com.lastma.services;

import com.lastma.data.models.Vehicle;
import com.lastma.data.repositories.VehicleRepository;
import com.lastma.dtos.requests.VehicleRequestDto;
import com.lastma.dtos.requests.UpdateVehicleRequestDto;
import com.lastma.dtos.response.VehicleResponseDto;
import com.lastma.dtos.response.UpdateVehicleResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository repository;

    @Override
    public VehicleResponseDto registerVehicle(VehicleRequestDto request) {
        Vehicle vehicle = new Vehicle();

        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setMake(request.getMake());
        vehicle.setColor(request.getColor());
        vehicle.setModel(request.getModel());

        repository.save(vehicle);

        VehicleResponseDto response = new VehicleResponseDto();
        response.setId(vehicle.getId());
        response.setPlateNumber(vehicle.getPlateNumber());
        response.setMake(vehicle.getMake());
        response.setColor(vehicle.getColor());
        response.setModel(vehicle.getModel());

        return response;
    }

    @Override
    public UpdateVehicleResponseDto updateVehicle(UpdateVehicleRequestDto request, String id) {
        Vehicle vehicle = repository.findById(id).orElse(null);

        if (vehicle == null) {
            return null;
        }

        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setMake(request.getMake());
        vehicle.setColor(request.getColor());
        vehicle.setModel(request.getModel());

        repository.save(vehicle);

        UpdateVehicleResponseDto response = new UpdateVehicleResponseDto();
        response.setId(vehicle.getId());
        response.setPlateNumber(vehicle.getPlateNumber());
        response.setMake(vehicle.getMake());
        response.setColor(vehicle.getColor());
        response.setModel(vehicle.getModel());

        return response;
    }

    @Override
    public VehicleResponseDto viewVehicle(String id) {
        Vehicle vehicle = repository.findById(id).orElse(null);

        if (vehicle == null) {
            return null;
        }

        VehicleResponseDto response = new VehicleResponseDto();
        response.setId(vehicle.getId());
        response.setPlateNumber(vehicle.getPlateNumber());
        response.setMake(vehicle.getMake());
        response.setColor(vehicle.getColor());
        response.setModel(vehicle.getModel());

        return response;
    }
}