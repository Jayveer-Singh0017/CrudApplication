package com.singh.CrudApp.dto;

import com.singh.CrudApp.model.Student;

public class Converter {

    public StudentResponse studentToStudentResponse(Student student){
        return new StudentResponse.StudentResponseBuilder()
                .rollNo(student.getRollNo())
                .name(student.getName())
                .section(student.getSection())
                .build();
    }
}
