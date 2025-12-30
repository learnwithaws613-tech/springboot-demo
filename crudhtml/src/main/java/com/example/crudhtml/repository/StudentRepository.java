package com.example.crudhtml.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.crudhtml.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
