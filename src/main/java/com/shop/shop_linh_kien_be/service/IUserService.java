package com.shop.shop_linh_kien_be.service;

import com.shop.shop_linh_kien_be.request.AuthRequest;
import com.shop.shop_linh_kien_be.request.ChangePasswordRequest;
import com.shop.shop_linh_kien_be.request.RegisterUserRequest;
import com.shop.shop_linh_kien_be.response.AuthResponse;
import com.shop.shop_linh_kien_be.response.UserResponse;
import org.springframework.data.domain.Page;

public interface IUserService {
    Page<UserResponse> findAll(int page, String username, String fullname, String email, String phone);

    void changeStatus(Integer id);

    AuthResponse login(AuthRequest request, boolean isAdmin);

    void register(RegisterUserRequest request);

    void changePassword(ChangePasswordRequest request);
    void forgetPassword(RegisterUserRequest request);
}
