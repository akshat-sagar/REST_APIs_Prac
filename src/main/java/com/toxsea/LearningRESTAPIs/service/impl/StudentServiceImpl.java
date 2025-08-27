package com.toxsea.LearningRESTAPIs.service.impl;

import com.toxsea.LearningRESTAPIs.dto.StudentDto;
import com.toxsea.LearningRESTAPIs.entity.Student;
import com.toxsea.LearningRESTAPIs.repository.StudentRepository;
import com.toxsea.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
//telling us ki ye service hai, business logic likhne ka kaam hoga yaha per
public class StudentServiceImpl implements StudentService {
//ye hamari persistance layer se baat kergi
    private final StudentRepository studentRepository;

    @Override
    public List<StudentDto> getAllStudents() {
        //iska kaam hai students leker ane ka
        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtoList = students
                .stream()
                .map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail()))
                .toList();

        return List.of();
    }

    @Override
    public StudentDto getStudentsById(Long id) {
        return null;
    }
}
