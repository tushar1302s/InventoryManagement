package com.example.InventoryManagement.Controller;

import com.example.InventoryManagement.Model.Product;
import com.example.InventoryManagement.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<Product> addProduct(@RequestBody  Product product){

        return productService.addProduct(product);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getProducts(){
        return productService.getProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductByID(@PathVariable int id){
        return productService.getProductByID(id);
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> getLowStockProducts(){
       return  productService.getLowQtyProducts();
    }

}
