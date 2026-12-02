package org.project.pharmacy.services;

import lombok.AllArgsConstructor;
import org.project.pharmacy.data.model.Customer;
import org.project.pharmacy.data.model.Item;
import org.project.pharmacy.data.model.Pharmacist;
import org.project.pharmacy.data.repository.AdminRepository;
import org.project.pharmacy.data.repository.CustomerRepository;
import org.project.pharmacy.data.repository.ItemRepository;
import org.project.pharmacy.data.repository.PharmacistRepository;
import org.project.pharmacy.dtos.request.ChangePharmacistRequestDto;
import org.project.pharmacy.dtos.request.ItemRequestDto;
import org.project.pharmacy.dtos.request.PharmacistRequestDto;
import org.project.pharmacy.dtos.request.UpdateRequestDto;
import org.project.pharmacy.dtos.response.*;
import org.project.pharmacy.exceptions.CustomerNotFoundException;
import org.project.pharmacy.exceptions.ItemNotFoundException;
import org.project.pharmacy.exceptions.PharmacistNotFoundException;
import org.project.pharmacy.utils.adminMapper.PharmacistMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AdminServicesImpl implements AdminService {
    private final PharmacistRepository pharmacistRepository;
    private final ItemRepository itemRepository;
    private final CustomerRepository customerRepository;
    private final AdminRepository adminRepository;

    @Override
    public PharmacistResponseDtos registerPharmacist(PharmacistRequestDto request) {
        Pharmacist pharmacist = new Pharmacist();

        PharmacistMapper.registerPharmacistMapper(pharmacist, request);
        pharmacistRepository.save(pharmacist);

        PharmacistResponseDtos response = new PharmacistResponseDtos();
        PharmacistMapper.registerPharmacistMapper(pharmacist, response);
        return response;
    }

    @Override
    public String removePharmacist(String  id) {
        pharmacistRepository.deleteById(id);

        return "deleted successfully";

    }

    @Override
    public ItemResponseDto addProduct(ItemRequestDto request) {
        Item item = new Item();
        PharmacistMapper.getProductMapper(item, request);
        itemRepository.save(item);

        ItemResponseDto response = new ItemResponseDto();
        PharmacistMapper.getProductMapper(item, response);
        return response;

    }

    @Override
    public UpdateResponseDto updateStock(UpdateRequestDto request, String itemId) {

        Item item = itemRepository.findById(itemId).orElseThrow(() -> new ItemNotFoundException("Item not found"));
        PharmacistMapper.updateStock(item, request);
        itemRepository.save(item);

        UpdateResponseDto response = new UpdateResponseDto();
        PharmacistMapper.updateStockMapper(item, response);

        return response;
    }

    //@Override
//public ViewResponseDto viewInventory(){
//    List<Item> item = itemRepository.findAll();
//    ViewResponseDto response = new ViewResponseDto();
//    PharmacistMapper.viewInventory(item, response);
//    return response;
//}
    @Override
    public void changePharmacist(ChangePharmacistRequestDto request, String id) {
        Pharmacist pharmacist = pharmacistRepository.findById(id).orElseThrow(() -> new PharmacistNotFoundException("Pharmacist not found"));

        PharmacistMapper.changePharmacistMapper(pharmacist, request);
        pharmacistRepository.save(pharmacist);
    }

    @Override
    public FindCustomerResponseDto findCustomer(String id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        FindCustomerResponseDto response = new FindCustomerResponseDto();

        PharmacistMapper.findCustomerMapper(customer, response);

        return response;
    }

//@Override
//public List<Item> checkExpiry(Long id){
//    List<Item> items = itemRepository.findAll();
//
//}
}
