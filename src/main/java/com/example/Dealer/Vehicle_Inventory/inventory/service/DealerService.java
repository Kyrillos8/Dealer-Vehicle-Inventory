package com.example.Dealer.Vehicle_Inventory.inventory.service;

import com.example.Dealer.Vehicle_Inventory.inventory.entity.Dealer;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.DealerCreateDto;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.DealerUpdateDto;
import com.example.Dealer.Vehicle_Inventory.inventory.exception.ResourceNotFoundException;
import com.example.Dealer.Vehicle_Inventory.inventory.repository.DealerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DealerService {

    private final DealerRepository dealerRepository;

    @Transactional
    public Dealer createDealer(DealerCreateDto dto, String tenantId) {
        Dealer dealer = Dealer.builder()
                .tenantId(tenantId)
                .name(dto.getName())
                .email(dto.getEmail())
                .subscriptionType(dto.getSubscriptionType())
                .build();
        return dealerRepository.save(dealer);
    }

    @Transactional(readOnly = true)
    public Dealer getDealer(UUID id, String tenantId) {
        return dealerRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));
    }

    @Transactional(readOnly = true)
    public Page<Dealer> getDealers(Pageable pageable, String tenantId) {
        return dealerRepository.findByTenantId(tenantId, pageable);
    }

    @Transactional
    public Dealer updateDealer(UUID id, DealerUpdateDto dto, String tenantId) {
        Dealer dealer = getDealer(id, tenantId);

        if (dto.getName() != null)
            dealer.setName(dto.getName());
        if (dto.getEmail() != null)
            dealer.setEmail(dto.getEmail());
        if (dto.getSubscriptionType() != null)
            dealer.setSubscriptionType(dto.getSubscriptionType());

        return dealerRepository.save(dealer);
    }

    @Transactional
    public void deleteDealer(UUID id, String tenantId) {
        Dealer dealer = getDealer(id, tenantId);
        dealerRepository.delete(dealer);
    }

    @Transactional(readOnly = true)
    public Map<String, Long> getAdminCounts() {
        List<Object[]> results = dealerRepository.countDealersBySubscriptionType();
        Map<String, Long> counts = new HashMap<>();
        // Initialize default
        counts.put("BASIC", 0L);
        counts.put("PREMIUM", 0L);

        for (Object[] result : results) {
            String type = result[0].toString();
            Long count = (Long) result[1];
            counts.put(type, count);
        }
        return counts;
    }
}
