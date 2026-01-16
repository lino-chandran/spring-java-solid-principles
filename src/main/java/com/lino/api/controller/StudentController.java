package com.lino.api.controller;

import com.lino.api.model.Student;
import com.lino.api.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/school/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    @PostMapping(path = "/save")
    public String saveStudent(Student student){
        studentService.saveStudent(student);
        return "Student saved successfully";
    }

    @GetMapping(path = "/all")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }
}
