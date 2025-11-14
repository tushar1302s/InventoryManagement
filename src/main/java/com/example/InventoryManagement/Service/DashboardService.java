package com.example.InventoryManagement.Service;


import com.example.InventoryManagement.Model.Product;
import com.example.InventoryManagement.Repo.ProductRepo;
import com.example.InventoryManagement.Repo.PurchaseRepo;
import com.example.InventoryManagement.Repo.SalesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DashboardService {

    @Autowired
    private ProductRepo productRepository;

    @Autowired
    private SalesRepo saleRepository;

    @Autowired
    private PurchaseRepo purchaseRepository;

    public Map<String, Object> getDashboardSummary(int lowStockThreshold) {
        Map<String, Object> summary = new HashMap<>();

        // 🧾 Total Sales
        Double totalSales = saleRepository.getTotalSalesAmount();
        summary.put("totalSales", totalSales != null ? totalSales : 0.0);

        // 📦 Total Purchases
        Double totalPurchases = purchaseRepository.getTotalPurchaseAmount();
        summary.put("totalPurchases", totalPurchases != null ? totalPurchases : 0.0);

        // 💰 Profit/Loss
        double profit = (totalSales != null ? totalSales : 0.0) - (totalPurchases != null ? totalPurchases : 0.0);
        summary.put("profitOrLoss", profit);

        // ⚠️ Low Stock Products
        List<Product> lowStockProducts = productRepository.findLowQtyProducts();
        summary.put("lowStockProducts", lowStockProducts);

        // 📊 Total Products
        summary.put("totalProducts", productRepository.count());

        return summary;
    }
}
