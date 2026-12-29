
package com.smartmatrix.studentcrud.repository;

import com.smartmatrix.studentcrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {
}
