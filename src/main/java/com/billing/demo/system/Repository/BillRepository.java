package com.billing.demo.system.Repository;

import com.billing.demo.system.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Integer> {
}