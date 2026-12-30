
package com.ocms.online_course_management.repository;

import com.ocms.online_course_management.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository
        extends JpaRepository<Instructor, Long> {

}
