package com.towkteam.app_ql_sanpham.controller;

import com.towkteam.app_ql_sanpham.model.Product;
import com.towkteam.app_ql_sanpham.service.CategoryService;
import com.towkteam.app_ql_sanpham.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import java.io.IOException;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @Autowired
    public ProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @ModelAttribute("currentPage")
    public String currentPage() {
        return "products";
    }

    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.findAll());
        return "products/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.findAll());
        return "products/add";
    }

    @PostMapping("/add")
    public String addProduct(@Valid @ModelAttribute("product") Product product,
            BindingResult result,
            @RequestParam("imageFile") MultipartFile imageFile,
            Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            return "products/add";
        }

        try {
            String fileName = productService.uploadImage(imageFile);
            if (fileName != null) {
                if (fileName.length() > 200) {
                    result.rejectValue("image", "image.name.too.long", "Tên hình ảnh không quá 200 kí tự");
                    model.addAttribute("categories", categoryService.findAll());
                    return "products/add";
                }
                product.setImage(fileName);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        productService.save(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Product product = productService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.findAll());
        return "products/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateProduct(@PathVariable("id") Long id, @Valid @ModelAttribute("product") Product product,
            BindingResult result, @RequestParam("imageFile") MultipartFile imageFile, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            return "products/edit";
        }

        try {
            String fileName = productService.uploadImage(imageFile);
            if (fileName != null) {
                if (fileName.length() > 200) {
                    result.rejectValue("image", "image.name.too.long", "Tên hình ảnh không quá 200 kí tự");
                    model.addAttribute("categories", categoryService.findAll());
                    return "products/edit";
                }
                product.setImage(fileName);
            } else {
                // Giữ ảnh cũ nếu không upload ảnh mới
                Product existingProduct = productService.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));
                product.setImage(existingProduct.getImage());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        product.setId(id);
        productService.save(product);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.deleteById(id);
        return "redirect:/products";
    }
}
