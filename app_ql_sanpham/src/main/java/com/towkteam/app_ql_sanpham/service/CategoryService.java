package com.towkteam.app_ql_sanpham.service;

import com.towkteam.app_ql_sanpham.model.Category;
import com.towkteam.app_ql_sanpham.repository.CategoryRepository;
import com.towkteam.app_ql_sanpham.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

      private final CategoryRepository categoryRepository;
      private final ProductRepository productRepository;

      @Autowired
      public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository) {
            this.categoryRepository = categoryRepository;
            this.productRepository = productRepository;
      }

      public List<Category> findAll() {
            return categoryRepository.findAll();
      }

      public Optional<Category> findById(Long id) {
            return categoryRepository.findById(id);
      }

      public Category save(Category category) {
            return categoryRepository.save(category);
      }

      /**
       * Xóa category theo id.
       * Nếu category có sản phẩm, ném RuntimeException.
       */
      public void deleteById(Long id) {
            long productCount = productRepository.countByCategoryId(id);
            if (productCount > 0) {
                  throw new RuntimeException(
                              "Không thể xóa danh mục này vì đang có " + productCount + " sản phẩm thuộc danh mục.");
            }
            categoryRepository.deleteById(id);
      }
}
