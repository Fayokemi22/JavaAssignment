package org.project.pharmacy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.pharmacy.data.model.Admin;
import org.project.pharmacy.dtos.request.PharmacistRequestDto;
import org.project.pharmacy.services.AdminService;
import org.project.pharmacy.services.AdminServicesImpl;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AdminTest {
   Admin admin;
//   AdminServicesImpl adminService;
    PharmacistRequestDto pharmacistRequest;

    @BeforeEach
    public void setup() {
        admin = new Admin();
        pharmacistRequest = new PharmacistRequestDto();
//        adminService = new AdminServicesImpl();

    }

    @Test
      void registerPharmacist() {
        pharmacistRequest.setName("kemisola");
        pharmacistRequest.setPhoneNumber("0912171682");



    }

}
