
package com.ocms.online_course_management.repository;

import com.ocms.online_course_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
