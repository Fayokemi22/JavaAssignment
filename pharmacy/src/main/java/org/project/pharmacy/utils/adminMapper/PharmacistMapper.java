package org.project.pharmacy.utils.adminMapper;

import org.project.pharmacy.data.model.Customer;
import org.project.pharmacy.data.model.Item;
import org.project.pharmacy.data.model.Pharmacist;
import org.project.pharmacy.data.model.Pharmacy;
import org.project.pharmacy.dtos.request.ChangePharmacistRequestDto;
import org.project.pharmacy.dtos.request.ItemRequestDto;
import org.project.pharmacy.dtos.request.PharmacistRequestDto;
import org.project.pharmacy.dtos.request.UpdateRequestDto;
import org.project.pharmacy.dtos.response.*;

public class PharmacistMapper {

    public static void registerPharmacistMapper(Pharmacist pharmacist, PharmacistResponseDtos response) {
        response.setId(pharmacist.getPharmacistId());
        response.setName(pharmacist.getName());
        response.setPhoneNumber(pharmacist.getPhoneNumber());
    }
    public static void registerPharmacistMapper(Pharmacist pharmacist, PharmacistRequestDto request){
        pharmacist.setName(request.getName());
        pharmacist.setPhoneNumber(request.getPhoneNumber());
    }
    public static void getProductMapper(Item item, ItemRequestDto request) {
        item.setExpiryDate(request.getExpiryDate());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        item.setName(request.getName());
    }
    public static void getProductMapper(Item item, ItemResponseDto response) {
        response.setItemId(item.getItemId());
        response.setPrice(item.getPrice());
        response.setQuantity(item.getQuantity());
        response.setName(item.getName());
        response.setExpiryDate(item.getExpiryDate());
    }
    public static void updateStock(Item item, UpdateRequestDto request){
        item.setName(request.getName());
        item.setPrice(request.getPrice());
        item.setQuantity(request.getQuantity());
        item.setExpiryDate(request.getExpiryDate());
    }
    public static void updateStockMapper(Item item, UpdateResponseDto response){
        response.setItemId(item.getItemId());
        response.setName(item.getName());
        response.setPrice(item.getPrice());
        response.setQuantity(item.getQuantity());
        response.setExpiryDate(item.getExpiryDate());
    }
    public static void setPharmacistMapper(Pharmacist pharmacist,PharmacistRequestDto request) {
      pharmacist.setName(request.getName());
      pharmacist.setPhoneNumber(request.getPhoneNumber());
    }
    public static void setPharmacyMapper(Pharmacist pharmacist, PharmacistResponseDtos response) {
        response.setId(pharmacist.getPharmacistId());
        response.setName(pharmacist.getName());
        response.setPhoneNumber(pharmacist.getPhoneNumber());
    }


    public static void changePharmacistMapper(Pharmacist pharmacist, ChangePharmacistRequestDto request) {
        pharmacist.setName(request.getName());
        pharmacist.setPhoneNumber(request.getPhoneNumber());
    }

    public static void findCustomerMapper(Customer customer, FindCustomerResponseDto response){
        response.setCustomerId(customer.getCustomerId());
        response.setCart(customer.getCart());
        response.setPurchaseHistory(customer.getPurchaseHistory());


    }
}
