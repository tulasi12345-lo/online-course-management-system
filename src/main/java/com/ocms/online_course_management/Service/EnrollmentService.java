
package com.ocms.online_course_management.Service;

import com.ocms.online_course_management.entity.Enrollment;
import com.ocms.online_course_management.repository.EnrollmentRepository;
import com.ocms.online_course_management.repository.StudentRepository;
import com.ocms.online_course_management.repository.CourseRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Locale;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository) {

        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    // Enroll a student after validating IDs and checking duplicates
    public Enrollment enrollStudent(Enrollment enrollment) {

        if (enrollment == null) {
            throw new IllegalArgumentException("Enrollment data is required");
        }

        if (enrollment.getStudentId() == null
                || !studentRepository.existsById(enrollment.getStudentId())) {
            throw new IllegalArgumentException("Student not found");
        }

        if (enrollment.getCourseId() == null
                || !courseRepository.existsById(enrollment.getCourseId())) {
            throw new IllegalArgumentException("Course not found");
        }

        if (enrollmentRepository.existsByStudentIdAndCourseId(
                enrollment.getStudentId(),
                enrollment.getCourseId())) {
            throw new IllegalArgumentException(
                    "Student is already enrolled in this course");
        }

        enrollment.setEnrollmentDate(LocalDate.now());
        enrollment.setStatus("ONGOING");
        enrollment.setProgressPercentage(0);

        return enrollmentRepository.save(enrollment);
    }

    // Get all enrollments
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    // Get enrollment by ID
    public Optional<Enrollment> getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    // Get enrollments for a course
    public List<Enrollment> getEnrollmentsByCourseId(Long courseId) {
        if (courseId == null || !courseRepository.existsById(courseId)) {
            throw new IllegalArgumentException("Course not found");
        }

        return enrollmentRepository.findByCourseId(courseId);
    }

    // Get completed enrollments
    public List<Enrollment> getCompletedEnrollments() {
        return enrollmentRepository.findByStatus("COMPLETED");
    }

    // Get enrollments for a student
    public List<Enrollment> getEnrollmentsByStudentId(Long studentId) {
        if (studentId == null || !studentRepository.existsById(studentId)) {
            throw new IllegalArgumentException("Student not found");
        }

        return enrollmentRepository.findByStudentId(studentId);
    }

    // Update student progress
    public Enrollment updateProgress(Long id, Integer progressPercentage) {

        if (progressPercentage == null
                || progressPercentage < 0
                || progressPercentage > 100) {
            throw new IllegalArgumentException(
                    "Progress must be between 0 and 100");
        }

        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Enrollment not found"));

        enrollment.setProgressPercentage(progressPercentage);

        if (progressPercentage == 100) {
            enrollment.setStatus("COMPLETED");
        } else {
            enrollment.setStatus("ONGOING");
        }

        return enrollmentRepository.save(enrollment);
    }

    // Update enrollment status
    public Enrollment updateStatus(Long id, String status) {

        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Enrollment not found"));

        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException(
                    "Status must be ONGOING or COMPLETED");
        }

        status = status.trim().toUpperCase(Locale.ROOT);

        if (!status.equals("ONGOING") && !status.equals("COMPLETED")) {
            throw new IllegalArgumentException(
                    "Status must be ONGOING or COMPLETED");
        }

        enrollment.setStatus(status);

        if (status.equals("COMPLETED")) {
            enrollment.setProgressPercentage(100);
        } else {
            enrollment.setProgressPercentage(0);
        }

        return enrollmentRepository.save(enrollment);
    }

    // Delete an enrollment
    public void deleteEnrollment(Long id) {

        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Enrollment not found"));

        enrollmentRepository.delete(enrollment);
    }
}
