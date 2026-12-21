package com.mitali.config;

import com.mitali.entity.StudentTable;
import com.mitali.repository.StudentRepository;
import com.mitali.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyRunner implements ApplicationRunner {

    @Autowired
    public StudentService studentService;

    private static void printStudent(StudentTable studentTable) {
        System.out.println("Studentid : " + studentTable.getSid());
        System.out.println("Name : " + studentTable.getSname());
        System.out.println("Age : " + studentTable.getAge());
        System.out.println("--".repeat(25));
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        StudentTable studentTable = new StudentTable();
        studentTable.setSname("BB");
        studentTable.setAge(26);

        studentService.SaveStudent(studentTable);
        printStudent(studentTable);

    }
}
