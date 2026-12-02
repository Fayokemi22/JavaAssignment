package org.project.pharmacy.data.model;

import lombok.Data;

@Data
public abstract class User {
    private String name;
    private String phoneNumber;

//    public String updateDetails(String name, String phoneNumber) {
//        this.name = name;
//        this.phoneNumber = phoneNumber;
//        return "Details updated";
//    }
}
