package com.ecommerce.api.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthRequest {
    private String clientName;
    private String clientEmail;
}