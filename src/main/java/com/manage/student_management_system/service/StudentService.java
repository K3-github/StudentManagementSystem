package com.manage.student_management_system.service;

import com.manage.student_management_system.entity.Student;

import java.util.List;

public interface StudentService {

    List<Student> getAllStudents();

    Student addStudent(Student student);

    Student updateStudent(Long id,String firstName,String lastName,String email);

    void deleteStudent(Long id);
}
