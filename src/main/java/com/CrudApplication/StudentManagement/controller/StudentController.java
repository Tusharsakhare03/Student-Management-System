package com.CrudApplication.StudentManagement.controller;

import com.CrudApplication.StudentManagement.entity.Student;
import com.CrudApplication.StudentManagement.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {


    private StudentService studentService;

    //Contraction autowire
    StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    //    This is creating students data from database using @PostMapping annotation
    @PostMapping("/addStudent")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student createStudent =studentService.addNewStudent(student);

        return ResponseEntity.status(HttpStatus.CREATED).body(createStudent);
    }

    //    This is getting single student data from database using @GetMapping annotation
    @GetMapping("/getStudent/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
       Student getStudentById = studentService.findStudentById(id);

       if (getStudentById == null) {
           return ResponseEntity.notFound().build();
       }
        return ResponseEntity.ok(getStudentById);
    }

    //    This is getting all student data from database using @GetMapping annotation
    @GetMapping("/getStudents")
    public ResponseEntity<List<Student>> getAllStudents(Student student) {
        List<Student> allStudnets = studentService.findStudent(student);
        if(allStudnets.isEmpty()) {
            ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(allStudnets);
    }

    //    This is update student data from database using @PutMapping annotation
    @PutMapping("/updateStudent/{id}")
    public  ResponseEntity<Student> updateStudent(@PathVariable Long id,@RequestBody Student student) {
        Student studentResponse = studentService.updateStudent(id,student);
        if(studentResponse == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentResponse);
    }

//    This is deleting student data from database using @DeleteMapping annotation
    @DeleteMapping("deleteStudent/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        Boolean deleteStudentResponse = studentService.deleteStudent(id);
        if(deleteStudentResponse == null) {
             ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Studnet Data Has Been Deleted Successfully...!");
    }


}
