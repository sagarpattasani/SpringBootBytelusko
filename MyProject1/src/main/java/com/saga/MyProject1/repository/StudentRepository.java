package com.saga.MyProject1.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.saga.MyProject1.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}