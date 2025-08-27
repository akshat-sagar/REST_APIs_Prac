package com.toxsea.LearningRESTAPIs.controller;

import com.toxsea.LearningRESTAPIs.dto.StudentDto;
import com.toxsea.LearningRESTAPIs.entity.Student;
import com.toxsea.LearningRESTAPIs.repository.StudentRepository;
import com.toxsea.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//it will help to make student related APIs
@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


//GET

    @GetMapping("/students")
    public List<StudentDto> getStudent(){
        return studentService.getAllStudents();

    }
    @GetMapping("/students/{id}")
    public String getStudentById(@PathVariable Long id){
        return studentService.getStudentsById(id);
    }




}
