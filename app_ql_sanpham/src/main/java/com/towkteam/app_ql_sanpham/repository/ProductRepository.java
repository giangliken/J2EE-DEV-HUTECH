package com.towkteam.app_ql_sanpham.repository;

import com.towkteam.app_ql_sanpham.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
      long countByCategoryId(Long categoryId);
}
