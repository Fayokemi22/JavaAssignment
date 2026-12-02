
package com.lastma.services;

import com.lastma.data.models.Driver;
import com.lastma.data.repositories.DriverRepository;
import com.lastma.dtos.requests.DriverRequest;
import com.lastma.dtos.requests.UpdateDriverRequest;
import com.lastma.dtos.response.DriverResponseDTo;
import com.lastma.dtos.response.UpdateDriverResponseDTo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;

    @Override
    public DriverResponseDTo driverResponse(DriverRequest request) {
        Driver driver = new Driver();

        driver.setDriverName(request.getDriverName());
        driver.setDriverLicense(request.getDriverLicense());
        driver.setPhoneNumber(request.getPhoneNumber());
        driver.setEmail(request.getEmail());
        driver.setVehicle(request.getVehicle());

        driverRepository.save(driver);

        DriverResponseDTo response = new DriverResponseDTo();
        response.setId(driver.getId());
        response.setDriverName(driver.getDriverName());
        response.setDriverLicense(driver.getDriverLicense());
        response.setPhoneNumber(driver.getPhoneNumber());
        response.setEmail(driver.getEmail());
        response.setVehicle(driver.getVehicle());

        return response;
    }

    @Override
    public UpdateDriverResponseDTo updateDriver(UpdateDriverRequest request, String id) {
        Driver driver = driverRepository.findById(id).orElse(null);

        if (driver == null) {
            return null;
        }

        driver.setDriverName(request.getDriverName());
        driver.setDriverLicense(request.getDriverLicense());
        driver.setPhoneNumber(request.getPhoneNumber());
        driver.setEmail(request.getEmail());
        driver.setVehicle(request.getVehicle());

        driverRepository.save(driver);

        UpdateDriverResponseDTo response = new UpdateDriverResponseDTo();
        response.setId(driver.getId());
        response.setDriverName(driver.getDriverName());
        response.setDriverLicense(driver.getDriverLicense());
        response.setPhoneNumber(driver.getPhoneNumber());
        response.setEmail(driver.getEmail());
        response.setVehicle(driver.getVehicle());

        return response;
    }

    @Override
    public DriverResponseDTo viewDriver(String id) {
        Driver driver = driverRepository.findById(id).orElse(null);

        if (driver == null) {
            return null;
        }

        DriverResponseDTo response = new DriverResponseDTo();
        response.setId(driver.getId());
        response.setDriverName(driver.getDriverName());
        response.setDriverLicense(driver.getDriverLicense());
        response.setPhoneNumber(driver.getPhoneNumber());
        response.setEmail(driver.getEmail());
        response.setVehicle(driver.getVehicle());

        return response;
    }
}
