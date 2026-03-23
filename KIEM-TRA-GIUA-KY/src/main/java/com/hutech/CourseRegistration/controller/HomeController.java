package com.hutech.CourseRegistration.controller;

import com.hutech.CourseRegistration.model.Course;
import com.hutech.CourseRegistration.service.CourseService;
import com.hutech.CourseRegistration.service.EnrollmentService;
import com.hutech.CourseRegistration.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping({"/", "/home"})
    public String index(Model model,
                        @RequestParam(value = "page", defaultValue = "0") int page,
                        @RequestParam(value = "keyword", required = false) String keyword) {
        int pageSize = 5; // 5 courses per page
        Page<Course> coursePage;

        if (keyword != null && !keyword.trim().isEmpty()) {
            coursePage = courseService.searchCourses(keyword.trim(), page, pageSize);
            model.addAttribute("keyword", keyword.trim());
        } else {
            coursePage = courseService.getCoursesWithPagination(page, pageSize);
        }

        model.addAttribute("title", "Trang chủ - Đăng ký học phần");
        model.addAttribute("courses", coursePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        model.addAttribute("totalItems", coursePage.getTotalElements());

        java.util.List<Long> enrolledCourseIds = new java.util.ArrayList<>();
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !auth.getPrincipal().equals("anonymousUser")) {
            String username = auth.getName();
            if (auth.getPrincipal() instanceof org.springframework.security.oauth2.core.user.OAuth2User) {
                username = ((org.springframework.security.oauth2.core.user.OAuth2User) auth.getPrincipal()).getAttribute("email");
            }
            java.util.Optional<com.hutech.CourseRegistration.model.Student> studentOpt = studentService.findByUsername(username);
            if(studentOpt.isEmpty()) {
                studentOpt = studentService.findByEmail(username);
            }
            if (studentOpt.isPresent()) {
                java.util.List<com.hutech.CourseRegistration.model.Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentOpt.get().getStudentId());
                enrolledCourseIds = enrollments.stream().map(e -> e.getCourse().getId()).collect(java.util.stream.Collectors.toList());
            }
        }
        model.addAttribute("enrolledCourseIds", enrolledCourseIds);

        return "index";
    }

    @GetMapping("/403")
    public String accessDenied(Model model) {
        model.addAttribute("title", "Truy cập bị từ chối");
        return "403";
    }
}
