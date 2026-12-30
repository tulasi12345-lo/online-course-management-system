
package com.ocms.online_course_management.controller;

import com.ocms.online_course_management.entity.Enrollment;
import com.ocms.online_course_management.Service.EnrollmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    // Enroll a student in a course
    @PostMapping
    public Enrollment enrollStudent(@RequestBody Enrollment enrollment) {
        return enrollmentService.enrollStudent(enrollment);
    }

    // Get all enrollments
    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    // Get an enrollment by ID
    @GetMapping("/{id}")
    public Optional<Enrollment> getEnrollmentById(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id);
    }

    // Get all students enrolled in a particular course
    @GetMapping("/course/{courseId}")
    public List<Enrollment> getEnrollmentsByCourse(
            @PathVariable Long courseId) {
        return enrollmentService.getEnrollmentsByCourseId(courseId);
    }

    // Update student progress
    @PutMapping("/{id}/progress")
    public Enrollment updateProgress(
            @PathVariable Long id,
            @RequestParam Integer progressPercentage) {
        return enrollmentService.updateProgress(id, progressPercentage);
    }

    // Update enrollment status
    @PutMapping("/{id}/status")
    public Enrollment updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return enrollmentService.updateStatus(id, status);
    }

    // Delete an enrollment
    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return "Enrollment deleted successfully";
    }

    @GetMapping("/completed")
    public List<Enrollment> getCompletedEnrollments() {
        return enrollmentService.getCompletedEnrollments();
    }

    @GetMapping("/student/{studentId}")
    public List<Enrollment> getEnrollmentsByStudentId(
            @PathVariable Long studentId) {
        return enrollmentService.getEnrollmentsByStudentId(studentId);
    }

}
