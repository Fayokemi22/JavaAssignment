package org.project.pharmacy.dtos.request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChangePharmacistRequestDto {
    private String name;
    private String phoneNumber;
}
