package com.example.InventoryManagement.Repo;

import com.example.InventoryManagement.Model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalesRepo extends JpaRepository<Sale ,Integer> {

    List<Sale> findByProductId(int productId);

    @Query("SELECT SUM(s.totAmount) FROM Sale s")
    Double getTotalSalesAmount();
}
