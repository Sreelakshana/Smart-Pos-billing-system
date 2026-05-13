package com.billing.demo.system.Service;

import com.billing.demo.system.Repository.BillRepository;
import com.billing.demo.system.model.Bill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BillingService {

    @Autowired
    private BillRepository repo;

    public void saveBill(Bill bill) {
        bill.setBillDate(LocalDate.now());
        repo.save(bill);
    }
    public double getTotalSales(){
    return repo.findAll().stream().mapToDouble(Bill::getTotal).sum();

    }
    public long getTotalBillsCount(){
        return repo.count();
    }
}