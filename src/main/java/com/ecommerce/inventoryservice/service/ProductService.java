package com.ecommerce.inventoryservice.service;

import com.ecommerce.inventoryservice.dto.OrderItemDTO;
import com.ecommerce.inventoryservice.dto.OrdersDTO;
import com.ecommerce.inventoryservice.dto.ProductDTO;
import com.ecommerce.inventoryservice.entity.Product;
import com.ecommerce.inventoryservice.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productrepo;
    private final ModelMapper modelmapper;

    public List<ProductDTO> getAllInventories(){
        List<Product> products = productrepo.findAll();
        return products.stream()
                .map(product -> modelmapper
                        .map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    public ProductDTO getProductById(Long productId){
        Product product = productrepo.findById(productId).orElseThrow();
        ProductDTO productdto = new ProductDTO();
        BeanUtils.copyProperties(product, productdto);
        return productdto;
    }
    @Transactional
    public Double reduceStock(OrdersDTO ordersdto){
        Double totalprice = 0.0;
        for(OrderItemDTO itemdto : ordersdto.getOrderItemList()){
            Long productId = itemdto.getProductId();
            Integer quantity = itemdto.getQuantity();

            Product product = productrepo.findById(productId)
                    .orElseThrow(
                            () -> new EntityNotFoundException(
                                    "product not available for this id"));
            if(product.getStock() < quantity){
                throw new RuntimeException(
                        "product cant be fulfilled by given quantity");
            }
            product.setStock(product.getStock()-quantity);
            totalprice+=product.getPrice()*quantity;
            productrepo.save(product);
        }
        return totalprice;
    }
}
