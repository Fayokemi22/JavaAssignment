package com.lastma.services;

import com.lastma.dtos.requests.OfficerRequestDto;
import com.lastma.dtos.requests.UpdateOfficerRequestDto;
import com.lastma.dtos.response.OfficerResponseDto;
import com.lastma.dtos.response.UpdateOfficerResponseDto;

public interface OfficerService {

    OfficerResponseDto registerOfficer(OfficerRequestDto request);

    UpdateOfficerResponseDto updateOfficer(UpdateOfficerRequestDto request, String id);

    OfficerResponseDto viewOfficer(String id);
}
