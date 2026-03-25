package com.example.Dealer.Vehicle_Inventory.inventory.dto;

import com.example.Dealer.Vehicle_Inventory.inventory.enums.VehicleStatus;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class VehicleUpdateDto {
    private String model;

    @Min(value = 0, message = "Price must be non-negative")
    private BigDecimal price;

    private VehicleStatus status;
}
