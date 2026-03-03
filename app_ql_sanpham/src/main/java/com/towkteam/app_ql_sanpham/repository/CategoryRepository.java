package com.towkteam.app_ql_sanpham.repository;

import com.towkteam.app_ql_sanpham.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
