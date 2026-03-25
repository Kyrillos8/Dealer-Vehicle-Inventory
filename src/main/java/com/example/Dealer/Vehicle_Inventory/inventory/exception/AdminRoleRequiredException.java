package com.example.Dealer.Vehicle_Inventory.inventory.exception;

public class AdminRoleRequiredException extends RuntimeException {
    public AdminRoleRequiredException(String message) {
        super(message);
    }
}
