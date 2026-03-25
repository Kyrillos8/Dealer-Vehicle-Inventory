package com.example.Dealer.Vehicle_Inventory.inventory.exception;

public class MissingTenantException extends RuntimeException {
    public MissingTenantException(String message) {
        super(message);
    }
}
