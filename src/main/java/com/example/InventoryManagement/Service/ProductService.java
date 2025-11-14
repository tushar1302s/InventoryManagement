package com.example.InventoryManagement.Service;

import com.example.InventoryManagement.Model.Product;
import com.example.InventoryManagement.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    public ResponseEntity<Product> addProduct(Product product){
        productRepo.save(product);

        return new ResponseEntity<>(product , HttpStatus.OK);
    }


    public ResponseEntity<List<Product>> getProducts() {

        List<Product> products = productRepo.findAll();
        return new ResponseEntity<>(products , HttpStatus.OK);
    }

    public ResponseEntity<Product> getProductByID(int id) {

        Optional<Product> product = productRepo.findById(id);
        if(product.isEmpty()) return new ResponseEntity<>(null , HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(product.get() , HttpStatus.OK);
    }

    public ResponseEntity<List<Product>> getLowQtyProducts() {
        List<Product> products = productRepo.findLowQtyProducts();
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
}
