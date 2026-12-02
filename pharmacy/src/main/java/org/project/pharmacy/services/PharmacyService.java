package org.project.pharmacy.services;

import org.project.pharmacy.dtos.request.*;
import org.project.pharmacy.dtos.response.PharmacistResponseDtos;
import org.project.pharmacy.dtos.response.SearchItemResponseDto;
import org.project.pharmacy.dtos.response.UpdateStockResponseDto;

import java.util.List;

public interface PharmacyService {

    AddItemResponseDto addItem(AddItemRequestDto request);

    UpdateStockResponseDto updateStock(UpdateStockRequestDto request, String itemId);

    //@Override
    //public List<ItemExpiryDateResponseDto> checkExpiry() {
    //    List<Item> expiredItems = itemRepository.findByExpiryDateBefore(LocalDate.now());
    //
    //}
    PharmacistResponseDtos registerPharmacist(PharmacistRequestDto request);

    String getPharmacist(String pharmacistId);

    PharmacistResponseDtos setPharmacist(PharmacistRequestDto request, String pharmacistId);

//    List<SearchItemResponseDto> searchItem(SearchItemRequestDto request, String itemId);
}
