
package com.lastma.services;

import com.lastma.data.models.Offense;
import com.lastma.data.repositories.OffenseRepository;
import com.lastma.dtos.requests.OffenseRequestDto;
import com.lastma.dtos.requests.UpdateOffenseRequestDto;
import com.lastma.dtos.response.OffenseResponseDto;
import com.lastma.dtos.response.UpdateOffenseResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OffenseServiceImpl implements OffenseService {

    private final OffenseRepository repository;

    @Override
    public OffenseResponseDto createOffense(OffenseRequestDto request) {
        Offense offense = new Offense();

        offense.setCode(request.getCode());
        offense.setName(request.getName());
        offense.setDescription(request.getDescription());
        offense.setPenaltyPoints(request.getPenaltyPoints());
        offense.setFirstOffenceFine(request.getFirstOffenceFine());
        offense.setSubsequentOffenceFine(request.getSubsequentOffenceFine());
        offense.setAdditionalPenaltyDescription(request.getAdditionalPenaltyDescription());
        offense.setActive(request.isActive());

        repository.save(offense);

        OffenseResponseDto response = new OffenseResponseDto();
        response.setId(offense.getId());
        response.setCode(offense.getCode());
        response.setName(offense.getName());
        response.setDescription(offense.getDescription());
        response.setPenaltyPoints(offense.getPenaltyPoints());
        response.setFirstOffenceFine(offense.getFirstOffenceFine());
        response.setSubsequentOffenceFine(offense.getSubsequentOffenceFine());
        response.setAdditionalPenaltyDescription(offense.getAdditionalPenaltyDescription());
        response.setActive(offense.isActive());

        return response;
    }

    @Override
    public UpdateOffenseResponseDto updateOffense(UpdateOffenseRequestDto request, String id) {
        Offense offense = repository.findById(id).orElse(null);

        if (offense == null) {
            return null;
        }

        offense.setCode(request.getCode());
        offense.setName(request.getName());
        offense.setDescription(request.getDescription());
        offense.setPenaltyPoints(request.getPenaltyPoints());
        offense.setFirstOffenceFine(request.getFirstOffenceFine());
        offense.setSubsequentOffenceFine(request.getSubsequentOffenceFine());
        offense.setAdditionalPenaltyDescription(request.getAdditionalPenaltyDescription());
        offense.setActive(request.isActive());

        repository.save(offense);

        UpdateOffenseResponseDto response = new UpdateOffenseResponseDto();
        response.setId(offense.getId());
        response.setCode(offense.getCode());
        response.setName(offense.getName());
        response.setDescription(offense.getDescription());
        response.setPenaltyPoints(offense.getPenaltyPoints());
        response.setFirstOffenceFine(offense.getFirstOffenceFine());
        response.setSubsequentOffenceFine(offense.getSubsequentOffenceFine());
        response.setAdditionalPenaltyDescription(offense.getAdditionalPenaltyDescription());
        response.setActive(offense.isActive());

        return response;
    }

    @Override
    public OffenseResponseDto viewOffense(String id) {
        Offense offense = repository.findById(id).orElse(null);

        if (offense == null) {
            return null;
        }

        OffenseResponseDto response = new OffenseResponseDto();
        response.setId(offense.getId());
        response.setCode(offense.getCode());
        response.setName(offense.getName());
        response.setDescription(offense.getDescription());
        response.setPenaltyPoints(offense.getPenaltyPoints());
        response.setFirstOffenceFine(offense.getFirstOffenceFine());
        response.setSubsequentOffenceFine(offense.getSubsequentOffenceFine());
        response.setAdditionalPenaltyDescription(offense.getAdditionalPenaltyDescription());
        response.setActive(offense.isActive());

        return response;
    }
}
