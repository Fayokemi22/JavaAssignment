
package com.lastma.services;

import com.lastma.data.models.Officer;
import com.lastma.data.repositories.OfficerRepository;
import com.lastma.dtos.requests.OfficerRequestDto;
import com.lastma.dtos.requests.UpdateOfficerRequestDto;
import com.lastma.dtos.response.OfficerResponseDto;
import com.lastma.dtos.response.UpdateOfficerResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OfficerServiceImpl implements OfficerService {

    private final OfficerRepository repository;

    @Override
    public OfficerResponseDto registerOfficer(OfficerRequestDto request) {


        Officer officer = new Officer();

        officer.setOfficerName(request.getOfficerName());
        officer.setOfficerNumber(request.getOfficerNumber());
        officer.setActive(request.isActive());

        repository.save(officer);

        OfficerResponseDto response = new OfficerResponseDto();
        response.setId(officer.getId());
        response.setOfficerName(officer.getOfficerName());
        response.setOfficerNumber(officer.getOfficerNumber());
        response.setActive(officer.isActive());

        return response;
    }

    @Override
    public UpdateOfficerResponseDto updateOfficer(UpdateOfficerRequestDto request, String id) {
        Officer officer = repository.findById(id).orElse(null);

        if (officer == null) {
            return null;
        }

        officer.setOfficerName(request.getOfficerName());
        officer.setOfficerNumber(request.getOfficerNumber());
        officer.setActive(request.isActive());

        repository.save(officer);

        UpdateOfficerResponseDto response = new UpdateOfficerResponseDto();
        response.setId(officer.getId());
        response.setOfficerName(officer.getOfficerName());
        response.setOfficerNumber(officer.getOfficerNumber());
        response.setActive(officer.isActive());

        return response;
    }

    @Override
    public OfficerResponseDto viewOfficer(String id) {
        Officer officer = repository.findById(id).orElse(null);

        if (officer == null) {
            return null;
        }

        OfficerResponseDto response = new OfficerResponseDto();
        response.setId(officer.getId());
        response.setOfficerName(officer.getOfficerName());
        response.setOfficerNumber(officer.getOfficerNumber());
        response.setActive(officer.isActive());

        return response;
    }
}
