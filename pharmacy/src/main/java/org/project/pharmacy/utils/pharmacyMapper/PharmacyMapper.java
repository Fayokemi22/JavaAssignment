package org.project.pharmacy.utils.pharmacyMapper;

import org.project.pharmacy.data.model.Item;
import org.project.pharmacy.data.model.Pharmacist;
import org.project.pharmacy.dtos.request.AddItemRequestDto;
import org.project.pharmacy.dtos.request.AddItemResponseDto;
import org.project.pharmacy.dtos.request.PharmacistRequestDto;
import org.project.pharmacy.dtos.request.UpdateStockRequestDto;
import org.project.pharmacy.dtos.response.PharmacistResponseDtos;
import org.project.pharmacy.dtos.response.UpdateStockResponseDto;

public class PharmacyMapper {
    public static void addItemMapper(Item item, AddItemRequestDto request) {
        item.setName(request.getName());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        item.setExpiryDate(request.getExpiryDate());
    }

    public static void addItemMapper(Item item, AddItemResponseDto response) {
        response.setItemId(item.getItemId());
        response.setExpiryDate(item.getExpiryDate());
        response.setQuantity(item.getQuantity());
        response.setPrice(item.getPrice());
        response.setName(item.getName());
    }
    public static void updateStockMapper(Item item, UpdateStockRequestDto request) {
        item.setQuantity(request.getQuantity());
        item.setPrice(request.getPrice());
        item.setExpiryDate(request.getExpiryDate());
        item.setName(request.getName());
    }

    public static void updateStockMapper(Item item, UpdateStockResponseDto response) {
        response.setItemId(item.getItemId());
        response.setExpiryDate(item.getExpiryDate());
        response.setQuantity(item.getQuantity());
        response.setPrice(item.getPrice());
        response.setName(item.getName());
    }
    public static void registerPharmacistMapper(Pharmacist pharmacist, PharmacistResponseDtos response) {
        response.setId(pharmacist.getPharmacistId());
        response.setName(pharmacist.getName());
        response.setPhoneNumber(pharmacist.getPhoneNumber());
    }
    public static void registerPharmacistMapper(Pharmacist pharmacist, PharmacistRequestDto request){
        pharmacist.setName(request.getName());
        pharmacist.setPhoneNumber(request.getPhoneNumber());
    }

    public static void setPharmacistMapper(Pharmacist pharmacist, PharmacistRequestDto request) {
        pharmacist.setName(request.getName());
        pharmacist.setPhoneNumber(request.getPhoneNumber());
    }
    public static void setPharmacistMapper(Pharmacist pharmacist, PharmacistResponseDtos response) {
        response.setId(pharmacist.getPharmacistId());
        response.setName(pharmacist.getName());
        response.setPhoneNumber(pharmacist.getPhoneNumber());
    }
}