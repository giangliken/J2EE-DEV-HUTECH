package com.hutech.CourseRegistration.config;

import com.hutech.CourseRegistration.model.*;
import com.hutech.CourseRegistration.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.count() == 0) {
            seedData();
        }
    }

    private void seedData() {
        // ===== Roles =====
        Role adminRole = new Role();
        adminRole.setName("ADMIN");
        Role studentRole = new Role();
        studentRole.setName("STUDENT");
        roleRepository.saveAll(Arrays.asList(adminRole, studentRole));

        // ===== Categories =====
        Category cat1 = new Category();
        cat1.setName("Công nghệ thông tin");
        Category cat2 = new Category();
        cat2.setName("Kinh tế");
        Category cat3 = new Category();
        cat3.setName("Ngoại ngữ");
        Category cat4 = new Category();
        cat4.setName("Khoa học cơ bản");
        categoryRepository.saveAll(Arrays.asList(cat1, cat2, cat3, cat4));

        // ===== Courses (12 courses for pagination demo) =====
        courseRepository.saveAll(Arrays.asList(
            createCourse("Lập trình Java", "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=400&h=300&fit=crop", 3, "TS. Nguyễn Văn A", cat1),
            createCourse("Cơ sở dữ liệu", "https://images.unsplash.com/photo-1544383835-bda2bc66a55d?w=400&h=300&fit=crop", 3, "ThS. Trần Thị B", cat1),
            createCourse("Phát triển Web", "https://images.unsplash.com/photo-1547658719-da2b51169166?w=400&h=300&fit=crop", 3, "TS. Lê Văn C", cat1),
            createCourse("Trí tuệ nhân tạo", "https://images.unsplash.com/photo-1677442135703-1787eea5ce01?w=400&h=300&fit=crop", 4, "PGS.TS. Phạm Văn D", cat1),
            createCourse("Mạng máy tính", "https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=400&h=300&fit=crop", 3, "ThS. Hoàng Thị E", cat1),
            createCourse("Kinh tế vi mô", "https://images.unsplash.com/photo-1554224155-6726b3ff858f?w=400&h=300&fit=crop", 3, "TS. Ngô Văn F", cat2),
            createCourse("Marketing căn bản", "https://images.unsplash.com/photo-1533750349088-cd871a92f312?w=400&h=300&fit=crop", 2, "ThS. Đặng Thị G", cat2),
            createCourse("Quản trị doanh nghiệp", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400&h=300&fit=crop", 3, "PGS.TS. Vũ Văn H", cat2),
            createCourse("Tiếng Anh giao tiếp", "https://images.unsplash.com/photo-1543109740-4bdb38fda756?w=400&h=300&fit=crop", 2, "ThS. Lý Thị I", cat3),
            createCourse("Tiếng Nhật cơ bản", "https://images.unsplash.com/photo-1528164344885-47b1492b7887?w=400&h=300&fit=crop", 2, "ThS. Bùi Văn K", cat3),
            createCourse("Toán cao cấp", "https://images.unsplash.com/photo-1635070041078-e363dbe005cb?w=400&h=300&fit=crop", 4, "TS. Trịnh Văn L", cat4),
            createCourse("Vật lý đại cương", "https://images.unsplash.com/photo-1636466497217-26a8cbeaf0aa?w=400&h=300&fit=crop", 3, "TS. Mai Thị M", cat4)
        ));

        // ===== Admin Account =====
        Student admin = new Student();
        admin.setUsername("admin");
        admin.setEmail("admin@hutech.edu.vn");
        admin.setPassword(passwordEncoder.encode("admin123"));
        Set<Role> adminRoles = new HashSet<>();
        adminRoles.add(adminRole);
        admin.setRoles(adminRoles);
        studentRepository.save(admin);

        // ===== Student Account =====
        Student student = new Student();
        student.setUsername("student");
        student.setEmail("student@hutech.edu.vn");
        student.setPassword(passwordEncoder.encode("student123"));
        Set<Role> studentRoles = new HashSet<>();
        studentRoles.add(studentRole);
        student.setRoles(studentRoles);
        studentRepository.save(student);

        System.out.println("✅ Data seeding completed: 2 Roles, 4 Categories, 12 Courses, 2 Accounts.");
    }

    private Course createCourse(String name, String image, int credits, String lecturer, Category category) {
        Course course = new Course();
        course.setName(name);
        course.setImage(image);
        course.setCredits(credits);
        course.setLecturer(lecturer);
        course.setCategory(category);
        return course;
    }
}
