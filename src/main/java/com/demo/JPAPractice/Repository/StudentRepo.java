package com.demo.JPAPractice.Repository;

import com.demo.JPAPractice.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long> {
}

