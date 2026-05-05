package com.example.studentcrud.repo;

import com.example.studentcrud.Student; 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 
public interface StudentRepository extends JpaRepository<Student, Integer> {
}