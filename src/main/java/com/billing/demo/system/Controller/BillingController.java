package com.billing.demo.system.Controller;

import com.billing.demo.system.Service.BillingService;
import com.billing.demo.system.model.Bill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class BillingController {

    @Autowired
    private BillingService service;

    @GetMapping("/billing")
    public String billingPage() {
        return "billing";
    }

    @PostMapping("/saveBill")
    public String saveBill(Bill bill, Model model) {

        service.saveBill(bill);

        model.addAttribute("bill", bill);

        return "invoice";
    }
}