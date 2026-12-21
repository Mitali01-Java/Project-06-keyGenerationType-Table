package com.mitali.service;

import com.mitali.entity.StudentTable;
import com.mitali.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    public StudentRepository studentRepository;

    public StudentTable SaveStudent(StudentTable studentTable){
        return studentRepository.save(studentTable);
    }
}
