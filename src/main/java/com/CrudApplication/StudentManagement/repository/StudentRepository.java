package com.CrudApplication.StudentManagement.repository;

import com.CrudApplication.StudentManagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//making a interface StudentRepository and inherite the JpaRepository<Student, Long>
public interface StudentRepository extends JpaRepository<Student, Long> {
}
