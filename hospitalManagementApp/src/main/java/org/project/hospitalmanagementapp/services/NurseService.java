package org.project.hospitalmanagementapp.services;

import org.project.hospitalmanagementapp.dtos.request.RegisterRequestDto;
import org.project.hospitalmanagementapp.dtos.request.UpdateRequestDto;
import org.project.hospitalmanagementapp.dtos.response.RegisterResponseDto;
import org.project.hospitalmanagementapp.dtos.response.UpdateResponseDto;
import org.project.hospitalmanagementapp.dtos.response.ViewPatientResponseDto;

public interface NurseService {
    RegisterResponseDto registerPatient(RegisterRequestDto request);

    UpdateResponseDto updatePatient(UpdateRequestDto request, String nurseId);

    ViewPatientResponseDto viewPatient(String nurseId);
}
