package org.project.hospitalmanagementapp.utils.nurseMapper;

import org.project.hospitalmanagementapp.data.model.Nurse;
import org.project.hospitalmanagementapp.dtos.request.RegisterRequestDto;
import org.project.hospitalmanagementapp.dtos.request.UpdateRequestDto;
import org.project.hospitalmanagementapp.dtos.response.RegisterResponseDto;
import org.project.hospitalmanagementapp.dtos.response.UpdateResponseDto;
import org.project.hospitalmanagementapp.dtos.response.ViewPatientResponseDto;

public class NurseMapper {
    public static void registerPatientMapper(Nurse nurse, RegisterRequestDto request) {
        nurse.setAddress(request.getAddress());
        nurse.setEmail(request.getEmail());
        nurse.setGender(request.getGender());
        nurse.setDepartment(request.getDepartment());
        nurse.setName(request.getName());

    }
    public static void registerPatientMapper(Nurse nurse, RegisterResponseDto response) {
        response.setNurseId(nurse.getNurseId());
        response.setName(nurse.getName());
        response.setEmail(nurse.getEmail());
//        response.setGender(nurse.getGender());
        response.setDepartment(nurse.getDepartment());
        response.setAddress(nurse.getAddress());
    }

    public static void updatePatientMapper(Nurse nurse, UpdateRequestDto request) {
        nurse.setAddress(request.getAddress());
        nurse.setEmail(request.getEmail());
        nurse.setGender(request.getGender());
        nurse.setDepartment(request.getDepartment());
        nurse.setName(request.getName());
    }
    public static void updatePatientMapper (Nurse nurse, UpdateResponseDto response) {
        response.setNurseId(nurse.getNurseId());
        response.setAddress(nurse.getAddress());
        response.setEmail(nurse.getEmail());
        response.setGender(nurse.getGender());
        response.setDepartment(nurse.getDepartment());
        response.setName(nurse.getName());

    }
    public static void viewPatientMapper(Nurse nurse, ViewPatientResponseDto response) {
        response.setNurseId(nurse.getNurseId());
        response.setName(nurse.getName());
        response.setEmail(nurse.getEmail());
        response.setGender(nurse.getGender());
        response.setAddress(nurse.getAddress());
        response.setDepartment(nurse.getDepartment());
    }
}
