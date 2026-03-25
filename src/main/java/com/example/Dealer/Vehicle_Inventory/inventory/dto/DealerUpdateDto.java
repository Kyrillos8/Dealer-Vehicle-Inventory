package com.example.Dealer.Vehicle_Inventory.inventory.dto;

import com.example.Dealer.Vehicle_Inventory.inventory.enums.SubscriptionType;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class DealerUpdateDto {
    private String name;

    @Email(message = "Email must be valid")
    private String email;

    private SubscriptionType subscriptionType;
}
