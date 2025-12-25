package com.manage.student_management_system.service.impl;

import com.manage.student_management_system.entity.Student;
import com.manage.student_management_system.repository.StudentRepository;
import com.manage.student_management_system.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, String firstName,String lastName, String email) {
        Student student=studentRepository
                .findById(id)
                .orElseThrow(()-> new RuntimeException("Student does not exists"));
        if(firstName!=null) student.setFirstName(firstName);
        if(lastName!=null) student.setLastName(lastName);
        if(email!=null) student.setEmail(email);
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student=studentRepository
                .findById(id)
                .orElseThrow(()-> new RuntimeException("Student does not exist"));
        studentRepository.deleteById(id);
    }
}
