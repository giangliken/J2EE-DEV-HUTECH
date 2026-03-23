package com.hutech.CourseRegistration.service;

import com.hutech.CourseRegistration.model.Role;
import com.hutech.CourseRegistration.model.Student;
import com.hutech.CourseRegistration.repository.RoleRepository;
import com.hutech.CourseRegistration.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Student registerStudent(String username, String email, String password) {
        if (studentRepository.existsByUsername(username)) {
            throw new RuntimeException("Username đã tồn tại!");
        }
        if (studentRepository.existsByEmail(email)) {
            throw new RuntimeException("Email đã tồn tại!");
        }

        Student student = new Student();
        student.setUsername(username);
        student.setEmail(email);
        student.setPassword(passwordEncoder.encode(password));

        // Assign STUDENT role by default
        Set<Role> roles = new HashSet<>();
        Optional<Role> studentRole = roleRepository.findByName("STUDENT");
        studentRole.ifPresent(roles::add);
        student.setRoles(roles);

        return studentRepository.save(student);
    }

    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }

    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }
}
