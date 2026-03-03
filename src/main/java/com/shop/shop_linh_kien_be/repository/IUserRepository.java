package com.shop.shop_linh_kien_be.repository;

import com.shop.shop_linh_kien_be.entity.Role;
import com.shop.shop_linh_kien_be.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IUserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {
    Optional<User> findByUsername(String username);

    User findByUsernameAndStatus(String username, String status);

    boolean existsByUsername(String username);

    User findByUsernameAndRole(String username, Role role);

    User findByEmail(String email);
}
