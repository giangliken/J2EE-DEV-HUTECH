package com.hutech.CourseRegistration.controller;

import com.hutech.CourseRegistration.model.Course;
import com.hutech.CourseRegistration.model.Enrollment;
import com.hutech.CourseRegistration.model.Student;
import com.hutech.CourseRegistration.service.CourseService;
import com.hutech.CourseRegistration.service.EnrollmentService;
import com.hutech.CourseRegistration.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentService studentService;

    @PostMapping("/enroll/{courseId}")
    public String enrollCourse(@PathVariable Long courseId, RedirectAttributes redirectAttributes) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        if (auth.getPrincipal() instanceof org.springframework.security.oauth2.core.user.OAuth2User) {
            username = ((org.springframework.security.oauth2.core.user.OAuth2User) auth.getPrincipal()).getAttribute("email");
        }

        Optional<Student> studentOpt = studentService.findByUsername(username);
        if (studentOpt.isEmpty()) {
            // Try by email (for OAuth2 users)
            studentOpt = studentService.findByEmail(username);
        }

        if (studentOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy tài khoản sinh viên!");
            return "redirect:/home";
        }

        Course course = courseService.getCourseById(courseId);
        if (course == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy học phần!");
            return "redirect:/home";
        }

        try {
            enrollmentService.enroll(studentOpt.get(), course);
            redirectAttributes.addFlashAttribute("success", "Đăng ký học phần \"" + course.getName() + "\" thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/home";
    }

    @GetMapping("/my-courses")
    public String myCourses(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        if (auth.getPrincipal() instanceof org.springframework.security.oauth2.core.user.OAuth2User) {
            username = ((org.springframework.security.oauth2.core.user.OAuth2User) auth.getPrincipal()).getAttribute("email");
        }

        Optional<Student> studentOpt = studentService.findByUsername(username);
        if (studentOpt.isEmpty()) {
            studentOpt = studentService.findByEmail(username);
        }

        if (studentOpt.isPresent()) {
            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentOpt.get().getStudentId());
            model.addAttribute("enrollments", enrollments);
        }

        model.addAttribute("title", "Học phần của tôi");
        return "my-courses";
    }
}
