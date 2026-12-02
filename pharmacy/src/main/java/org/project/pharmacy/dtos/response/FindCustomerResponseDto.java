package org.project.pharmacy.dtos.response;

import lombok.Data;
import org.project.pharmacy.data.model.CartItem;
import org.project.pharmacy.data.model.Purchase;

import java.util.List;

@Data
public class FindCustomerResponseDto {
    private String customerId;
    private List<CartItem> cart;
    private List<Purchase> purchaseHistory;
}
