package com.ecommerce.model.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderDTO {

    private Integer userId;
    private String shippingAddress; 
    private List<Item> items;

    @Data
    public static class Item {
        private Integer productId;
        private Integer quantity;
    }
}