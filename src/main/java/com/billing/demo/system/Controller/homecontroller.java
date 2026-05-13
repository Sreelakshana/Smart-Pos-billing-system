package com.billing.demo.system.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class homecontroller {
    @GetMapping("/")
    public String loginpage(){
        return "login";
    }
    @GetMapping("/dashboard")
    public String dashboardpage(){
        return"dashboard";
    }
}
