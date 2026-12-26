package com.SpringJpaOne.Controller;
import com.SpringJpaOne.entity.Student;
import com.SpringJpaOne.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentSerice;
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentSerice.save(student));
    }
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity.ok(studentSerice.getAllStudent());
    }
    @GetMapping("/byId{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable int studentId){
        return ResponseEntity.ok(studentSerice.findStudetById(studentId));
    }
}
