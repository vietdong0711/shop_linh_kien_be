package com.shop.shop_linh_kien_be.security;

import com.shop.shop_linh_kien_be.entity.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Getter
@Setter
public class CustomUserDetail extends org.springframework.security.core.userdetails.User {
    private Integer id;

    public CustomUserDetail(User user, Collection<GrantedAuthority> grantedAuthorities) {
        super(user.getUsername(), user.getPassword(), grantedAuthorities);
        this.id = user.getId();
    }
}
