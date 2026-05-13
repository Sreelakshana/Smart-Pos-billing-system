package com.billing.demo.system.Repository;

import com.billing.demo.system.model.BillItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillItemRepository extends JpaRepository<BillItem, Integer> {
    List<BillItem> findByBillId(int billId);
}