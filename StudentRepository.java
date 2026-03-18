package org.example.basicsetup.repository;

import org.example.basicsetup.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
}