package org.project.pharmacy.services;


import org.project.pharmacy.data.model.Item;
import org.project.pharmacy.dtos.request.ChangePharmacistRequestDto;
import org.project.pharmacy.dtos.request.ItemRequestDto;
import org.project.pharmacy.dtos.request.PharmacistRequestDto;
import org.project.pharmacy.dtos.request.UpdateRequestDto;
import org.project.pharmacy.dtos.response.*;

import java.util.List;

public interface AdminService {

    PharmacistResponseDtos registerPharmacist(PharmacistRequestDto request);

    String removePharmacist(String id);

    ItemResponseDto addProduct(ItemRequestDto request);

//    ViewResponseDto viewInventory(Long id);

    UpdateResponseDto updateStock(UpdateRequestDto request, String itemId);

    void changePharmacist(ChangePharmacistRequestDto request, String id);

    FindCustomerResponseDto findCustomer(String id);

//    List<Item> checkExpiry(Long id);
}
