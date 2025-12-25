package com.manage.student_management_system.controller;

import com.manage.student_management_system.entity.Student;
import com.manage.student_management_system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> students=studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }
    @PostMapping("/addNew")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
      return ResponseEntity.ok(studentService.addStudent(student));
    }

    @PutMapping("/update/{stdId}")
    public ResponseEntity<Student> updateStudent(@PathVariable("stdId") Long id, @RequestBody Map<String,String> payload){
        String firstName=payload.get("firstName");
        String lastName=payload.get("lastName");
        String email=payload.get("email");
        return ResponseEntity.ok(studentService.updateStudent(id,firstName,lastName,email));
    }

    @DeleteMapping("/delete/{stdId}")
    public ResponseEntity<String> deleteStudent(@PathVariable("stdId") Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student is deleted successfully");
    }
}
