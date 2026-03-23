package com.hutech.CourseRegistration.service;

import com.hutech.CourseRegistration.model.Course;
import com.hutech.CourseRegistration.model.Enrollment;
import com.hutech.CourseRegistration.model.Student;
import com.hutech.CourseRegistration.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public boolean isAlreadyEnrolled(Long studentId, Long courseId) {
        return enrollmentRepository.existsByStudentStudentIdAndCourseId(studentId, courseId);
    }

    public Enrollment enroll(Student student, Course course) {
        if (isAlreadyEnrolled(student.getStudentId(), course.getId())) {
            throw new RuntimeException("Bạn đã đăng ký học phần này rồi!");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDate.now());
        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentStudentId(studentId);
    }
}
