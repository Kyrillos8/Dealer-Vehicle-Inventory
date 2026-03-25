package com.example.Dealer.Vehicle_Inventory.inventory.dto;

import com.example.Dealer.Vehicle_Inventory.inventory.enums.SubscriptionType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DealerCreateDto {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "SubscriptionType is required")
    private SubscriptionType subscriptionType;
}
