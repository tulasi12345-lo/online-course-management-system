
package com.ocms.online_course_management.repository;

import com.ocms.online_course_management.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByCourseId(Long courseId);

    List<Enrollment> findByStatus(String status);

    List<Enrollment> findByStudentId(Long studentId);

    boolean existsByStudentIdAndCourseId(
            Long studentId, Long courseId);
}
