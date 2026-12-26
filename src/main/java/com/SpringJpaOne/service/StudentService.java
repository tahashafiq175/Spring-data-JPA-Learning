package com.SpringJpaOne.service;

import com.SpringJpaOne.entity.Student;
import com.SpringJpaOne.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;
    public Student save(Student student) {
        student.getLaptop().setStudent(student);
        Student save = studentRepository.save(student);
        return save;
    }

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public Student findStudetById(int id) {
        return studentRepository.findById(id).orElseThrow(()->new RuntimeException());
    }
}
