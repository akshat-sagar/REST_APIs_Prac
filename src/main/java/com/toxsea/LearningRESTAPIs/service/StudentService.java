package com.toxsea.LearningRESTAPIs.service;

import com.toxsea.LearningRESTAPIs.dto.StudentDto;

import java.util.List;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentsById(Long id);
    //this is a method of our interface getAllStudents


}
