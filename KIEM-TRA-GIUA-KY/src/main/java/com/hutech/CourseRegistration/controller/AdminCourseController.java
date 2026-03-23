package com.hutech.CourseRegistration.controller;

import com.hutech.CourseRegistration.model.Course;
import com.hutech.CourseRegistration.model.Category;
import com.hutech.CourseRegistration.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminCourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/courses")
    public String listCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {
        org.springframework.data.domain.Page<Course> coursePage = courseService.getCoursesWithPagination(page, size);
        model.addAttribute("title", "Quản lý học phần");
        model.addAttribute("courses", coursePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        model.addAttribute("size", size);
        return "admin/courses";
    }

    @GetMapping("/courses/create")
    public String createCourseForm(Model model) {
        model.addAttribute("title", "Thêm học phần");
        model.addAttribute("course", new Course());
        model.addAttribute("categories", courseService.getAllCategories());
        return "admin/course-form";
    }

    @PostMapping("/courses/create")
    public String createCourse(@ModelAttribute Course course,
                                @RequestParam("categoryId") Long categoryId,
                                @RequestParam(value = "imageFile", required = false) org.springframework.web.multipart.MultipartFile imageFile,
                                RedirectAttributes redirectAttributes) {
        List<Category> categories = courseService.getAllCategories();
        Category category = categories.stream()
                .filter(c -> c.getId().equals(categoryId))
                .findFirst().orElse(null);
        course.setCategory(category);
        
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String fileName = org.springframework.util.StringUtils.cleanPath(imageFile.getOriginalFilename());
                String uniqueFileName = java.util.UUID.randomUUID().toString() + "_" + fileName;
                java.nio.file.Path uploadPath = java.nio.file.Paths.get("src/main/resources/static/upload");
                if (!java.nio.file.Files.exists(uploadPath)) {
                    java.nio.file.Files.createDirectories(uploadPath);
                }
                java.nio.file.Path filePath = uploadPath.resolve(uniqueFileName);
                java.nio.file.Files.copy(imageFile.getInputStream(), filePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                course.setImage("/upload/" + uniqueFileName);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        courseService.saveCourse(course);
        redirectAttributes.addFlashAttribute("success", "Thêm học phần thành công!");
        return "redirect:/admin/courses";
    }

    @GetMapping("/courses/edit/{id}")
    public String editCourseForm(@PathVariable Long id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/admin/courses";
        }
        model.addAttribute("title", "Sửa học phần");
        model.addAttribute("course", course);
        model.addAttribute("categories", courseService.getAllCategories());
        return "admin/course-form";
    }

    @PostMapping("/courses/edit/{id}")
    public String updateCourse(@PathVariable Long id,
                                @ModelAttribute Course course,
                                @RequestParam("categoryId") Long categoryId,
                                @RequestParam(value = "imageFile", required = false) org.springframework.web.multipart.MultipartFile imageFile,
                                RedirectAttributes redirectAttributes) {
        Course existing = courseService.getCourseById(id);
        if (existing == null) {
            return "redirect:/admin/courses";
        }
        existing.setName(course.getName());

        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String fileName = org.springframework.util.StringUtils.cleanPath(imageFile.getOriginalFilename());
                String uniqueFileName = java.util.UUID.randomUUID().toString() + "_" + fileName;
                java.nio.file.Path uploadPath = java.nio.file.Paths.get("src/main/resources/static/upload");
                if (!java.nio.file.Files.exists(uploadPath)) {
                    java.nio.file.Files.createDirectories(uploadPath);
                }
                java.nio.file.Path filePath = uploadPath.resolve(uniqueFileName);
                java.nio.file.Files.copy(imageFile.getInputStream(), filePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                existing.setImage("/upload/" + uniqueFileName);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (course.getImage() != null && !course.getImage().isEmpty()) {
            existing.setImage(course.getImage());
        }

        existing.setCredits(course.getCredits());
        existing.setLecturer(course.getLecturer());

        List<Category> categories = courseService.getAllCategories();
        Category category = categories.stream()
                .filter(c -> c.getId().equals(categoryId))
                .findFirst().orElse(null);
        existing.setCategory(category);

        courseService.saveCourse(existing);
        redirectAttributes.addFlashAttribute("success", "Cập nhật học phần thành công!");
        return "redirect:/admin/courses";
    }

    @GetMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        courseService.deleteCourse(id);
        redirectAttributes.addFlashAttribute("success", "Xóa học phần thành công!");
        return "redirect:/admin/courses";
    }
}
