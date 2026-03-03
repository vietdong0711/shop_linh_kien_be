package com.shop.shop_linh_kien_be.repository;

import com.shop.shop_linh_kien_be.entity.Category;
import com.shop.shop_linh_kien_be.entity.DeletedStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICategoryRepository extends JpaRepository<Category, Integer>, JpaSpecificationExecutor<Category> {
    boolean existsByNameAndIdNot(String name, Integer id);

    List<Category> findByDeleted(DeletedStatus deleted);
}
