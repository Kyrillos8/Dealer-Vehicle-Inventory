package com.example.Dealer.Vehicle_Inventory.inventory.controller;

import com.example.Dealer.Vehicle_Inventory.inventory.entity.Vehicle;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.VehicleCreateDto;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.VehicleFilterDto;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.VehicleUpdateDto;
import com.example.Dealer.Vehicle_Inventory.inventory.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicle createVehicle(@RequestHeader("X-Tenant-Id") String tenantId,
            @Valid @RequestBody VehicleCreateDto dto) {
        return vehicleService.createVehicle(dto, tenantId);
    }

    @GetMapping(params = "id")
    public Vehicle getVehicle(@RequestHeader("X-Tenant-Id") String tenantId, @RequestParam("id") UUID id) {
        return vehicleService.getVehicle(id, tenantId);
    }

    @GetMapping
    public Page<Vehicle> getVehicles(@RequestHeader("X-Tenant-Id") String tenantId, VehicleFilterDto filter,
            Pageable pageable) {
        return vehicleService.getVehicles(filter, pageable, tenantId);
    }

    @PatchMapping(params = "id")
    public Vehicle updateVehicle(@RequestHeader("X-Tenant-Id") String tenantId, @RequestParam("id") UUID id,
            @Valid @RequestBody VehicleUpdateDto dto) {
        return vehicleService.updateVehicle(id, dto, tenantId);
    }

    @DeleteMapping(params = "id")
    public java.util.Map<String, String> deleteVehicle(@RequestHeader("X-Tenant-Id") String tenantId,
            @RequestParam("id") UUID id) {
        vehicleService.deleteVehicle(id, tenantId);
        return java.util.Map.of("message", "Vehicle deleted successfully");
    }
}
