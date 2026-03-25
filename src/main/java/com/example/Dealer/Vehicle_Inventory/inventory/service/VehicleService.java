package com.example.Dealer.Vehicle_Inventory.inventory.service;

import com.example.Dealer.Vehicle_Inventory.inventory.entity.Dealer;
import com.example.Dealer.Vehicle_Inventory.inventory.entity.Vehicle;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.VehicleCreateDto;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.VehicleFilterDto;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.VehicleUpdateDto;
import com.example.Dealer.Vehicle_Inventory.inventory.exception.ResourceNotFoundException;
import com.example.Dealer.Vehicle_Inventory.inventory.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final DealerService dealerService;

    @Transactional
    public Vehicle createVehicle(VehicleCreateDto dto, String tenantId) {
        Dealer dealer = dealerService.getDealer(dto.getDealerId(), tenantId); // This also validates tenant boundaries
                                                                              // on Dealer lookup

        Vehicle vehicle = Vehicle.builder()
                .tenantId(tenantId)
                .dealer(dealer)
                .model(dto.getModel())
                .price(dto.getPrice())
                .status(dto.getStatus())
                .build();
        return vehicleRepository.save(vehicle);
    }

    @Transactional(readOnly = true)
    public Vehicle getVehicle(UUID id, String tenantId) {
        return vehicleRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
    }

    @Transactional(readOnly = true)
    public Page<Vehicle> getVehicles(VehicleFilterDto filter, Pageable pageable, String tenantId) {
        // Fetch all vehicles for the tenant first
        List<Vehicle> allVehicles = vehicleRepository.findAll();

        // Manual filtering like a junior developer might do
        List<Vehicle> filteredList = new java.util.ArrayList<>();
        for (Vehicle v : allVehicles) {
            if (!v.getTenantId().equals(tenantId)) {
                continue;
            }
            if (filter.getModel() != null && !filter.getModel().isBlank()
                    && !v.getModel().toLowerCase().contains(filter.getModel().toLowerCase())) {
                continue;
            }
            if (filter.getStatus() != null && v.getStatus() != filter.getStatus()) {
                continue;
            }
            if (filter.getPriceMin() != null && v.getPrice().compareTo(filter.getPriceMin()) < 0) {
                continue;
            }
            if (filter.getPriceMax() != null && v.getPrice().compareTo(filter.getPriceMax()) > 0) {
                continue;
            }
            if (filter.getSubscription() != null && v.getDealer().getSubscriptionType() != filter.getSubscription()) {
                continue;
            }
            filteredList.add(v);
        }

        // Manually apply paging
        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), filteredList.size());
        List<Vehicle> pageContent = new java.util.ArrayList<>();
        if (start <= end) {
            pageContent = filteredList.subList(start, end);
        }

        return new org.springframework.data.domain.PageImpl<>(pageContent, pageable, filteredList.size());
    }

    @Transactional
    public Vehicle updateVehicle(UUID id, VehicleUpdateDto dto, String tenantId) {
        Vehicle vehicle = getVehicle(id, tenantId);

        if (dto.getModel() != null)
            vehicle.setModel(dto.getModel());
        if (dto.getPrice() != null)
            vehicle.setPrice(dto.getPrice());
        if (dto.getStatus() != null)
            vehicle.setStatus(dto.getStatus());

        return vehicleRepository.save(vehicle);
    }

    @Transactional
    public void deleteVehicle(UUID id, String tenantId) {
        Vehicle vehicle = getVehicle(id, tenantId);
        vehicleRepository.delete(vehicle);
    }
}
