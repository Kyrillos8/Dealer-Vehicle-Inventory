package com.example.Dealer.Vehicle_Inventory.inventory.controller;

import com.example.Dealer.Vehicle_Inventory.inventory.service.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import com.example.Dealer.Vehicle_Inventory.inventory.exception.AdminRoleRequiredException;
import org.springframework.web.bind.annotation.RequestHeader;

@RestController
@RequestMapping("/admin/dealers")
@RequiredArgsConstructor
public class AdminDealerController {

    private final DealerService dealerService;

    @GetMapping("/countBySubscription")
    public Map<String, Long> getCountBySubscription(@RequestHeader(value = "X-Role", required = false) String role) {
        if (!"GLOBAL_ADMIN".equals(role)) {
            throw new AdminRoleRequiredException("GLOBAL_ADMIN role is required");
        }
        return dealerService.getAdminCounts();
    }
}
