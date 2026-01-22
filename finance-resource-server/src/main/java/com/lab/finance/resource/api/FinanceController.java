package com.lab.finance.resource.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FinanceController {

    @GetMapping("/finance/health")
    public String health() {
        return "Finance Resource Server running on 8083 ✅";
    }

    @GetMapping("/finance/info")
    public String info() {
        return "Finance data accessed ✅ (scope: finance required)";
    }
}
