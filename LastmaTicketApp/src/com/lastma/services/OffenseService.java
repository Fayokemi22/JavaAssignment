package com.lastma.services;

import com.lastma.dtos.requests.OffenseRequestDto;
import com.lastma.dtos.requests.UpdateOffenseRequestDto;
import com.lastma.dtos.response.OffenseResponseDto;
import com.lastma.dtos.response.UpdateOffenseResponseDto;

public interface OffenseService {
    OffenseResponseDto createOffense(OffenseRequestDto request);

    UpdateOffenseResponseDto updateOffense(UpdateOffenseRequestDto request, String id);

    OffenseResponseDto viewOffense(String id);
}
