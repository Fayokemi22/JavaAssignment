package org.project.pharmacy.services;

import lombok.AllArgsConstructor;
import org.project.pharmacy.data.model.Item;
import org.project.pharmacy.data.model.Pharmacist;
import org.project.pharmacy.data.repository.ItemRepository;
import org.project.pharmacy.data.repository.PharmacistRepository;
import org.project.pharmacy.data.repository.PharmacyRepository;
import org.project.pharmacy.dtos.request.*;
import org.project.pharmacy.dtos.response.PharmacistResponseDtos;
import org.project.pharmacy.dtos.response.UpdateStockResponseDto;
import org.project.pharmacy.exceptions.ItemNotFoundException;
import org.project.pharmacy.exceptions.PharmacistNotFoundException;
import org.project.pharmacy.utils.adminMapper.PharmacistMapper;
import org.project.pharmacy.utils.pharmacyMapper.PharmacyMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PharmacyServiceImpl implements PharmacyService {
    private final PharmacyRepository pharmacyRepository;
    private final ItemRepository itemRepository;
    private final PharmacistRepository pharmacistRepository;

    @Override
    public AddItemResponseDto addItem(AddItemRequestDto request) {
        Item item = new Item();
        PharmacyMapper.addItemMapper(item, request);
        itemRepository.save(item);

    AddItemResponseDto response = new AddItemResponseDto();
    PharmacyMapper.addItemMapper(item, response);
    return response;
    }

@Override
public UpdateStockResponseDto updateStock(UpdateStockRequestDto request, String itemId){
Item item = itemRepository.findById(itemId).orElseThrow(()->new ItemNotFoundException("Item not found"));
PharmacyMapper.updateStockMapper(item, request);
itemRepository.save(item);

UpdateStockResponseDto response = new UpdateStockResponseDto();
PharmacyMapper.updateStockMapper(item, response);
return response;
}
//@Override
//public List<SearchItemResponseDto> searchItem(SearchItemRequestDto request, String itemId) {
//    List<Item> items = itemRepository.findById(itemId);
//
//}

//@Override
//public List<ItemExpiryDateResponseDto> checkExpiry() {
//    List<Item> expiredItems = itemRepository.findByExpiryDateBefore(LocalDate.now());
//
//}
@Override
public PharmacistResponseDtos registerPharmacist(PharmacistRequestDto request) {
    Pharmacist pharmacist = new Pharmacist();

    PharmacyMapper.registerPharmacistMapper(pharmacist, request);
    pharmacistRepository.save(pharmacist);

    PharmacistResponseDtos response = new PharmacistResponseDtos();
    PharmacyMapper.registerPharmacistMapper(pharmacist, response);
    return response;
}
@Override
public String getPharmacist(String pharmacistId) {
        pharmacistRepository.findById(pharmacistId).orElseThrow(() -> new PharmacistNotFoundException("Pharmacist not found"));

    return "successfully seen";
}

@Override
public PharmacistResponseDtos setPharmacist(PharmacistRequestDto request, String pharmacistId) {
        Pharmacist pharmacist = pharmacistRepository.findById(pharmacistId).orElseThrow(() -> new PharmacistNotFoundException("Pharmacist not found"));
    PharmacyMapper.setPharmacistMapper(pharmacist, request);
    pharmacistRepository.save(pharmacist);

    PharmacistResponseDtos response = new PharmacistResponseDtos();
    PharmacyMapper.setPharmacistMapper(pharmacist, response);
    return response;
}

//    @Override
//    public List<ItemResponseDto> getInventory(String pharmacyId) {

//    }


}
