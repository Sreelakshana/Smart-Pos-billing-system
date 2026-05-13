package com.billing.demo.system.Service;

import com.billing.demo.system.Repository.BillRepository;
import com.billing.demo.system.model.Bill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    @Autowired
    private BillRepository repo;

    public List<Bill> getAllBills() {
        return repo.findAll();
    }

    public double getTotalSales() {
        return repo.findAll().stream().mapToDouble(Bill::getTotal).sum();
    }

    public long getTotalBillsCount() {
        return repo.count();
    }
}