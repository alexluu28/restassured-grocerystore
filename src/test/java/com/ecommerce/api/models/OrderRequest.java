package com.ecommerce.api.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderRequest {
    private String cartId;
    private String customerName;
}