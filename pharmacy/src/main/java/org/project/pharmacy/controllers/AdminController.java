package org.project.pharmacy.controllers;

import lombok.AllArgsConstructor;
import org.project.pharmacy.dtos.request.*;
import org.project.pharmacy.dtos.response.ItemResponseDto;
import org.project.pharmacy.dtos.response.PharmacistResponseDtos;
import org.project.pharmacy.dtos.response.UpdateResponseDto;
import org.project.pharmacy.services.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/create")
    public ResponseEntity<PharmacistResponseDtos> registerPharmacist(@RequestBody PharmacistRequestDto request) {
        PharmacistResponseDtos response = adminService.registerPharmacist(request);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/remove")
    public ResponseEntity<String> removePharmacist(@RequestParam String id) {
      String response = adminService.removePharmacist(id);
      return ResponseEntity.ok(response);
    }
    @PostMapping("/item/create")
    public ResponseEntity<ItemResponseDto> addProduct(@RequestBody ItemRequestDto request) {
    ItemResponseDto response = adminService.addProduct(request);
    return ResponseEntity.ok(response);
    }
    @PutMapping
    public ResponseEntity<UpdateResponseDto> updatePharmacist(@RequestBody UpdateRequestDto request, @RequestParam String id) {
        UpdateResponseDto response = adminService.updateStock(request,id);
        return  ResponseEntity.ok(response);
    }
    @PutMapping
    public ResponseEntity<Void> changePharmacist(@RequestBody ChangePharmacistRequestDto request, @PathVariable String id) {
        adminService.changePharmacist(request, id);
        return ResponseEntity.ok().build();
    }


}
