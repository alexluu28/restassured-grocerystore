package com.ecommerce.api.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartItem {
    private int productId;
    private int quantity;
}