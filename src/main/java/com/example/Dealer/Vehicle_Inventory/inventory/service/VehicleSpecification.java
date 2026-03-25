package com.example.Dealer.Vehicle_Inventory.inventory.service;

import com.example.Dealer.Vehicle_Inventory.inventory.entity.Vehicle;
import com.example.Dealer.Vehicle_Inventory.inventory.dto.VehicleFilterDto;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;
import java.util.List;

public class VehicleSpecification {

    public static Specification<Vehicle> build(String tenantId, VehicleFilterDto filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 1. Enforce tenant ID
            predicates.add(cb.equal(root.get("tenantId"), tenantId));

            // 2. Filters
            if (filter.getModel() != null && !filter.getModel().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("model")), "%" + filter.getModel().toLowerCase() + "%"));
            }

            if (filter.getStatus() != null) {
                predicates.add(cb.equal(root.get("status"), filter.getStatus()));
            }

            if (filter.getPriceMin() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), filter.getPriceMin()));
            }

            if (filter.getPriceMax() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), filter.getPriceMax()));
            }

            if (filter.getSubscription() != null) {
                Join<Object, Object> dealerJoin = root.join("dealer");
                predicates.add(cb.equal(dealerJoin.get("subscriptionType"), filter.getSubscription()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
