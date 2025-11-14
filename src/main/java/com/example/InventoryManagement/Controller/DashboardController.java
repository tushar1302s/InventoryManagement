package com.example.InventoryManagement.Controller;


import com.example.InventoryManagement.Service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // ✅ Dashboard Summary Endpoint
    @GetMapping
    public ResponseEntity<Map<String, Object>> getDashboardSummary(
            @RequestParam(defaultValue = "10") int lowStockThreshold) {

        Map<String, Object> summary = dashboardService.getDashboardSummary(lowStockThreshold);
        return ResponseEntity.ok(summary);
    }
}
