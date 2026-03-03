package com.towkteam.app_ql_sanpham.service;

import com.towkteam.app_ql_sanpham.model.Product;
import com.towkteam.app_ql_sanpham.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

      private final ProductRepository productRepository;
      private final String UPLOAD_DIR = "uploads/";

      @Autowired
      public ProductService(ProductRepository productRepository) {
            this.productRepository = productRepository;
            createUploadsDir();
      }

      private void createUploadsDir() {
            try {
                  Path path = Paths.get(UPLOAD_DIR);
                  if (!Files.exists(path)) {
                        Files.createDirectories(path);
                  }
            } catch (IOException e) {
                  e.printStackTrace();
            }
      }

      public List<Product> findAll() {
            return productRepository.findAll();
      }

      public Optional<Product> findById(Long id) {
            return productRepository.findById(id);
      }

      public Product save(Product product) {
            return productRepository.save(product);
      }

      /**
       * Upload ảnh và gán tên file vào product.
       * 
       * @return tên file đã lưu, hoặc null nếu không có file.
       */
      public String uploadImage(MultipartFile imageFile) throws IOException {
            if (imageFile == null || imageFile.isEmpty()) {
                  return null;
            }
            String fileName = imageFile.getOriginalFilename();
            Path path = Paths.get(UPLOAD_DIR + fileName);
            Files.write(path, imageFile.getBytes());
            return fileName;
      }

      /**
       * Xóa product theo id, đồng thời xóa file ảnh trong thư mục uploads.
       */
      public void deleteById(Long id) {
            Product product = productRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));

            // Xóa ảnh nếu có
            if (product.getImage() != null && !product.getImage().isEmpty()) {
                  try {
                        Path imagePath = Paths.get(UPLOAD_DIR + product.getImage());
                        Files.deleteIfExists(imagePath);
                  } catch (IOException e) {
                        e.printStackTrace();
                  }
            }

            productRepository.deleteById(id);
      }
}
