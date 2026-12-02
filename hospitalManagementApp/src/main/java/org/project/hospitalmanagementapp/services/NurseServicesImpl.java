package org.project.hospitalmanagementapp.services;

import lombok.AllArgsConstructor;
import org.project.hospitalmanagementapp.data.model.Nurse;
import org.project.hospitalmanagementapp.data.repository.NurseRepository;
import org.project.hospitalmanagementapp.dtos.request.RegisterRequestDto;
import org.project.hospitalmanagementapp.dtos.request.UpdateRequestDto;
import org.project.hospitalmanagementapp.dtos.response.RegisterResponseDto;
import org.project.hospitalmanagementapp.dtos.response.UpdateResponseDto;
import org.project.hospitalmanagementapp.dtos.response.ViewPatientResponseDto;
import org.project.hospitalmanagementapp.exceptions.NoPatientFoundException;
import org.project.hospitalmanagementapp.utils.nurseMapper.NurseMapper;

@AllArgsConstructor
public class NurseServicesImpl implements NurseService {

private final NurseRepository nurseRepository;

@Override
public RegisterResponseDto registerPatient(RegisterRequestDto request){

Nurse nurse = new Nurse();
NurseMapper.registerPatientMapper(nurse,request);
nurseRepository.save(nurse);

RegisterResponseDto response = new RegisterResponseDto();
NurseMapper.registerPatientMapper(nurse,response);
return response;
}

@Override
public UpdateResponseDto updatePatient(UpdateRequestDto request, String nurseId){
Nurse nurse =nurseRepository.findById(nurseId).orElseThrow(()-> new NoPatientFoundException("Patient not found"));
NurseMapper.updatePatientMapper(nurse,request);
nurseRepository.save(nurse);

 UpdateResponseDto response = new UpdateResponseDto();

 NurseMapper.updatePatientMapper(nurse,response);
 return response;

}
@Override
public ViewPatientResponseDto viewPatient(String nurseId){
   Nurse nurse = nurseRepository.findById(nurseId).orElseThrow(()-> new NoPatientFoundException("Patient not found"));
   ViewPatientResponseDto response = new ViewPatientResponseDto();
   NurseMapper.viewPatientMapper(nurse,response);
   return response;
}


}
