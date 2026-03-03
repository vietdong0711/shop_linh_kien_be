package com.shop.shop_linh_kien_be.request;

import lombok.Data;

@Data
public class RegisterUserRequest {
    private String username;
    private String password;
    private String fullname;
    private String email;
    private String phone;
    private String address;
}
