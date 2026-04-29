package com.ecommerce.inventoryservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProductDTO {

    private Long productId;

    private String title;

    private Double price;

    private Integer stock;
}
