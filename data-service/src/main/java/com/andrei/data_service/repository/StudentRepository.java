package com.andrei.data_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.andrei.data_service.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}