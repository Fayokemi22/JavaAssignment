package org.project.hospitalmanagementapp.controllers;

import lombok.AllArgsConstructor;
import org.project.hospitalmanagementapp.dtos.request.RegisterRequestDto;
import org.project.hospitalmanagementapp.dtos.request.UpdateRequestDto;
import org.project.hospitalmanagementapp.dtos.response.RegisterResponseDto;
import org.project.hospitalmanagementapp.dtos.response.UpdateResponseDto;
import org.project.hospitalmanagementapp.dtos.response.ViewPatientResponseDto;
import org.project.hospitalmanagementapp.services.NurseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController

public class NurseController {
 private final NurseService nurseService;


 @PostMapping("/createPatientAccount")
     ResponseEntity<RegisterResponseDto> registerPatient(@RequestBody RegisterRequestDto registerRequestDto) {
     RegisterResponseDto registerResponseDto = nurseService.registerPatient(registerRequestDto);
     return ResponseEntity.ok(registerResponseDto);
 }
@PutMapping("/updatePatientAccount")
    ResponseEntity<UpdateResponseDto> updatePatient(@RequestBody UpdateRequestDto updateRequestDto, @RequestParam String nurseId) {
     UpdateResponseDto updateResponseDto = nurseService.updatePatient(updateRequestDto, nurseId);
     return ResponseEntity.ok(updateResponseDto);
}
@GetMapping ("/viewPatientAccount")
    ResponseEntity<ViewPatientResponseDto> viewPatient(@RequestParam String nurseId) {
     ViewPatientResponseDto viewPatientResponseDto = nurseService.viewPatient(nurseId);
     return ResponseEntity.ok(viewPatientResponseDto);
}
}
