package com.lab.hr.resource.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HrController {

    @GetMapping("/hr/health")
    public String health() {
        return "HR Resource Server running on 8081 ✅";
    }

    @GetMapping("/hr/info")
    public String info() {
        return "HR data accessed ✅ (scope: hr required)";
    }
}
