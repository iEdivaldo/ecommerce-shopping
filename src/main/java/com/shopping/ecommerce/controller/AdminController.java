package com.shopping.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @GetMapping("/")
    public String dashboard() {
        return "admin-dashboard";
    }

    @GetMapping("/adminSetsiteName")
    public String adminSetsiteName() {
        return "admin-set-name";
    }
}
