package com.bai_03.repository;

import com.bai_03.entity.AppUser;
import com.bai_03.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    List<PurchaseOrder> findByUser(AppUser user);
}