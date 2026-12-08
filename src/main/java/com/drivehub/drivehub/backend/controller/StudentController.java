package com.drivehub.drivehub.backend.controller;

import com.drivehub.drivehub.backend.entity.Student;
import com.drivehub.drivehub.backend.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Long userId) {
        Optional<Student> student = studentRepository.findByUserId(userId);
        return student.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/profile")
    public ResponseEntity<Student> saveOrUpdateProfile(@RequestBody Student incoming) {
        Student student = studentRepository.findByUserId(incoming.getUserId())
                .orElseGet(Student::new);

        student.setUserId(incoming.getUserId());
        student.setRegisterNo(incoming.getRegisterNo());
        student.setDepartment(incoming.getDepartment());
        student.setCgpa(incoming.getCgpa());
        student.setArrears(incoming.getArrears());
        student.setSkills(incoming.getSkills());
        student.setResumeUrl(incoming.getResumeUrl());

        Student saved = studentRepository.save(student);
        return ResponseEntity.ok(saved);
    }
}