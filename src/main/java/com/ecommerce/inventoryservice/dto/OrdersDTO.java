package com.ecommerce.inventoryservice.dto;

import com.ecommerce.inventoryservice.entity.status.OrderStatus;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.util.List;

@Data
public class OrdersDTO {

    private List<OrderItemDTO> orderItemList;

}