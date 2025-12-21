package com.ecommerce.api.models;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor // Required by Jackson for deserialization
@AllArgsConstructor // Useful for creating objects in tests

public class OrderRequest {
    private String testCaseName;
    private String cartId;
    private String customerName;
}