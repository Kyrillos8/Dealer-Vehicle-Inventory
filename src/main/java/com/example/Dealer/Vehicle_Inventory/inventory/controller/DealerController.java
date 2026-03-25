package com.example.Dealer.Vehicle_Inventory.inventory.controller;

import com.example.Dealer.Vehicle_Inventory.inventory.entity.Dealer;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.DealerCreateDto;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.DealerUpdateDto;
import com.example.Dealer.Vehicle_Inventory.inventory.service.DealerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/dealers")
@RequiredArgsConstructor
public class DealerController {

    private final DealerService dealerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Dealer createDealer(@RequestHeader("X-Tenant-Id") String tenantId, @Valid @RequestBody DealerCreateDto dto) {
        return dealerService.createDealer(dto, tenantId);
    }

    @GetMapping
    public Page<Dealer> getDealers(@RequestHeader("X-Tenant-Id") String tenantId, Pageable pageable) {
        return dealerService.getDealers(pageable, tenantId);
    }

    @GetMapping(params = "id")
    public Dealer getDealer(@RequestHeader("X-Tenant-Id") String tenantId, @RequestParam("id") UUID id) {
        return dealerService.getDealer(id, tenantId);
    }

    @PatchMapping(params = "id")
    public Dealer updateDealer(@RequestHeader("X-Tenant-Id") String tenantId, @RequestParam("id") UUID id,
            @Valid @RequestBody DealerUpdateDto dto) {
        return dealerService.updateDealer(id, dto, tenantId);
    }

    @DeleteMapping(params = "id")
    public java.util.Map<String, String> deleteDealer(@RequestHeader("X-Tenant-Id") String tenantId,
            @RequestParam("id") UUID id) {
        dealerService.deleteDealer(id, tenantId);
        return java.util.Map.of("message", "Dealer deleted successfully");
    }
}
