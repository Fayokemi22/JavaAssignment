package com.lastma.services;

import com.lastma.dtos.requests.DriverRequest;
import com.lastma.dtos.requests.UpdateDriverRequest;
import com.lastma.dtos.response.DriverResponseDTo;
import com.lastma.dtos.response.UpdateDriverResponseDTo;

public interface DriverService {
    DriverResponseDTo driverResponse(DriverRequest request);

    UpdateDriverResponseDTo updateDriver(UpdateDriverRequest request, String id);

    DriverResponseDTo viewDriver(String id);
}
