package org.project.pharmacy.controllers;

import lombok.AllArgsConstructor;
import org.project.pharmacy.dtos.request.AddItemRequestDto;
import org.project.pharmacy.dtos.request.AddItemResponseDto;
import org.project.pharmacy.dtos.request.PharmacistRequestDto;
import org.project.pharmacy.dtos.request.UpdateStockRequestDto;
import org.project.pharmacy.dtos.response.PharmacistResponseDtos;
import org.project.pharmacy.dtos.response.UpdateStockResponseDto;
import org.project.pharmacy.services.PharmacyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/pharmacy")
public class PharmacyController {
    private PharmacyService pharmacyService;

@PostMapping
    public ResponseEntity<AddItemResponseDto> addItem(@RequestBody AddItemRequestDto request) {
    AddItemResponseDto response = pharmacyService.addItem(request);
    return ResponseEntity.ok(response);
}
@PutMapping
    public ResponseEntity <UpdateStockResponseDto> updateStock(@RequestBody UpdateStockRequestDto request, @RequestParam String itemId) {
    UpdateStockResponseDto response = pharmacyService.updateStock(request, itemId);
    return ResponseEntity.ok(response);
}
@PostMapping
    public ResponseEntity<PharmacistResponseDtos> pharmacist(@RequestBody PharmacistRequestDto request) {
    PharmacistResponseDtos response = pharmacyService.registerPharmacist(request);
    return ResponseEntity.ok(response);
}
@PutMapping
    public ResponseEntity<String> getPharmacist(@RequestParam String pharmacistId) {
    pharmacyService.getPharmacist(pharmacistId);
    return ResponseEntity.ok("successfully seen");
}
@PutMapping
    public ResponseEntity<PharmacistResponseDtos> setPharmacist(@RequestBody PharmacistRequestDto request, @RequestParam String pharmacistId) {
    PharmacistResponseDtos response = pharmacyService.setPharmacist(request, pharmacistId);
    return ResponseEntity.ok(response);
}
}
