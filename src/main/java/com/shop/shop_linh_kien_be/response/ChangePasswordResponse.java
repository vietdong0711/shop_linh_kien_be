package com.shop.shop_linh_kien_be.response;

import lombok.Data;

@Data
public class ChangePasswordResponse {
    private boolean changeSuccess;
    private boolean changeFailed;
}
