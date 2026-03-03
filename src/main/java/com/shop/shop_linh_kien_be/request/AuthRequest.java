package com.shop.shop_linh_kien_be.request;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
