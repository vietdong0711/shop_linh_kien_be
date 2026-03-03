package com.shop.shop_linh_kien_be.controller;

import com.shop.shop_linh_kien_be.request.AuthRequest;
import com.shop.shop_linh_kien_be.request.ChangePasswordRequest;
import com.shop.shop_linh_kien_be.request.RegisterUserRequest;
import com.shop.shop_linh_kien_be.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private IUserService userService;

    @PostMapping("/admin/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        return new ResponseEntity<>(userService.login(request, true), HttpStatus.OK);
    }
    //user

    @PostMapping("/user/login")
    public ResponseEntity<?> loginUser(@RequestBody AuthRequest request) {
        return new ResponseEntity<>(userService.login(request, false), HttpStatus.OK);
    }

    @PostMapping("/user/register")
    public ResponseEntity<?> register(@RequestBody RegisterUserRequest request) {
        userService.register(request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/user/change-password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequest request) {
        userService.changePassword(request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/user/forget-password")
    public ResponseEntity<?> forgetPassword(@RequestBody RegisterUserRequest request) {
        userService.forgetPassword(request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
