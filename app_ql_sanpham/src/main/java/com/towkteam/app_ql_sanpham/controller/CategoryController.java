package com.towkteam.app_ql_sanpham.controller;

import com.towkteam.app_ql_sanpham.model.Category;
import com.towkteam.app_ql_sanpham.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/categories")
public class CategoryController {

      private final CategoryService categoryService;

      @Autowired
      public CategoryController(CategoryService categoryService) {
            this.categoryService = categoryService;
      }

      @ModelAttribute("currentPage")
      public String currentPage() {
            return "categories";
      }

      @GetMapping
      public String listCategories(Model model) {
            model.addAttribute("categories", categoryService.findAll());
            return "categories/list";
      }

      @GetMapping("/add")
      public String showAddForm(Model model) {
            model.addAttribute("category", new Category());
            return "categories/add";
      }

      @PostMapping("/add")
      public String addCategory(@Valid @ModelAttribute("category") Category category,
                  BindingResult result) {
            if (result.hasErrors()) {
                  return "categories/add";
            }
            categoryService.save(category);
            return "redirect:/categories";
      }

      @GetMapping("/edit/{id}")
      public String showEditForm(@PathVariable("id") Long id, Model model) {
            Category category = categoryService.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Invalid category Id:" + id));
            model.addAttribute("category", category);
            return "categories/edit";
      }

      @PostMapping("/edit/{id}")
      public String updateCategory(@PathVariable("id") Long id,
                  @Valid @ModelAttribute("category") Category category,
                  BindingResult result) {
            if (result.hasErrors()) {
                  return "categories/edit";
            }
            category.setId(id);
            categoryService.save(category);
            return "redirect:/categories";
      }

      @GetMapping("/delete/{id}")
      public String deleteCategory(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
            try {
                  categoryService.deleteById(id);
                  redirectAttributes.addFlashAttribute("successMessage", "Xóa danh mục thành công!");
            } catch (RuntimeException e) {
                  redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            }
            return "redirect:/categories";
      }
}
