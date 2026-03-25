package com.example.Dealer.Vehicle_Inventory.inventory.dto;

import com.example.Dealer.Vehicle_Inventory.inventory.enums.SubscriptionType;
import com.example.Dealer.Vehicle_Inventory.inventory.enums.VehicleStatus;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class VehicleFilterDto {
    private String model;
    private VehicleStatus status;
    private BigDecimal priceMin;
    private BigDecimal priceMax;
    private SubscriptionType subscription;
}
