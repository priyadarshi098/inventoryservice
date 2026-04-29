package com.ecommerce.inventoryservice.controller;

import com.ecommerce.inventoryservice.dto.OrdersDTO;
import com.ecommerce.inventoryservice.dto.ProductDTO;
import com.ecommerce.inventoryservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productservice;

    @GetMapping("/myp")
    public String getMessage(){
         return "yuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuuu";
    }

    @GetMapping
    public List<ProductDTO> getAllProducts(){
        System.out.println("eeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee");
        return productservice.getAllInventories();
    }

    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){
        return productservice.getProductById(id);
    }

    @PutMapping("/reducestock")
    public ResponseEntity<Double> reduceStock(
            @RequestBody OrdersDTO ordersdto){
        System.out.println("99999999999999999999999999999999999999999999"+ordersdto);
        Double totalprice = productservice.reduceStock(ordersdto);
        return ResponseEntity.ok(totalprice);
    }
}
