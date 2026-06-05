package com.bai_03.service;

import com.bai_03.dto.OrderSummaryDTO;
import com.bai_03.entity.AppUser;
import com.bai_03.entity.PurchaseOrder;
import com.bai_03.repository.AppUserRepository;
import com.bai_03.repository.PurchaseOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    @Autowired
    private PurchaseOrderRepository orderRepository;
    @Autowired private AppUserRepository userRepository;

    public OrderSummaryDTO getMySummary() {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        AppUser currentUser = userRepository.findByUsername(currentUsername).orElseThrow();

        List<PurchaseOrder> allOrders = orderRepository.findByUser(currentUser);

        double totalSpent = allOrders.stream()
                .filter(order -> "COMPLETED".equals(order.getStatus()))
                .flatMap(order -> order.getItems().stream())
                .mapToDouble(item -> item.getQuantity() * item.getUnitPrice())
                .sum();

        List<String> purchasedItems = allOrders.stream()
                .filter(order -> "COMPLETED".equals(order.getStatus()))
                .flatMap(order -> order.getItems().stream())
                .map(item -> item.getProduct().getName())
                .distinct()
                .toList();

        return new OrderSummaryDTO(totalSpent, purchasedItems);
    }
}