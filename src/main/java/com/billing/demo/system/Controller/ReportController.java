package com.billing.demo.system.Controller;


import com.billing.demo.system.Service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    @Autowired
    private ReportService service;

    @GetMapping("/reports")
    public String reportsPage(Model model) {

        model.addAttribute("totalSales", service.getTotalSales());
        model.addAttribute("billCount", service.getTotalBillsCount());
        model.addAttribute("bills", service.getAllBills());

        return "reports";
    }
}