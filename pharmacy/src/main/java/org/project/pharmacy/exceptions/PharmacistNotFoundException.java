package org.project.pharmacy.exceptions;

public class PharmacistNotFoundException extends RuntimeException {
    public PharmacistNotFoundException(String message) {
        super(message);
    }
}
