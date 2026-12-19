package com.CrudApplication.StudentManagement.service;

import com.CrudApplication.StudentManagement.entity.Student;
import com.CrudApplication.StudentManagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    //constructor autowire
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    //this function helps to creating student from database.
    public Student addNewStudent(Student student) {
        Student createdStudent = studentRepository.save(student);
        return createdStudent;
    }

    //this finction helps to getting a single student using Optional and return it.
    public Student findStudentById(Long id) {
        Optional<Student> studentResponse = studentRepository.findById(id);
        if(studentResponse.isPresent()) {
            return studentResponse.get();
        }
        return null;
    }

    //this function helps to getting all student data and return the student list
    public List<Student> findStudent(Student student) {
        List<Student> allStudent = studentRepository.findAll();
        return allStudent;
    }

    //this function helps to update student by Student ID
    public Student updateStudent(Long id, Student student) {
        Optional<Student> studentResponse = studentRepository.findById(id);
        if(studentResponse.isEmpty()){
            return null;
            }
        Student updatedStudent = studentResponse.get();
        updatedStudent.setId(student.getId());
        updatedStudent.setName(student.getName());
        updatedStudent.setSurname(student.getSurname());
        updatedStudent.setEmail(student.getEmail());
        updatedStudent.setPhone(student.getPhone());
        updatedStudent.setAddress(student.getAddress());
        updatedStudent.setCource_name(student.getCource_name());

        return updatedStudent ;
        }

        //this function helps to delete student using by student ID
    public Boolean deleteStudent(Long id) {
        Boolean deleted = studentRepository.existsById(id);
        if(!deleted){
            return false;
        }
        studentRepository.deleteById(id);
        return true;

    }
}
