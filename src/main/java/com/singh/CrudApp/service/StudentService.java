package com.singh.CrudApp.service;


import com.singh.CrudApp.dto.Converter;
import com.singh.CrudApp.dto.StudentResponse;
import com.singh.CrudApp.exception.DataIntegrityViolation;
import com.singh.CrudApp.exception.IdNotExistException;
import com.singh.CrudApp.model.Student;
import com.singh.CrudApp.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public String addStudent(Student student) {
        if (studentRepo.existsByEmail(student.getEmail())) {
            throw new DataIntegrityViolation("email id is already registered.");
        } else {
            studentRepo.save(student);
        }

        return "Student added successful.";
    }

    public StudentResponse getStudent(int id) {

        if(!studentRepo.existsById(id)){
            throw new IdNotExistException("Id is not exist");
        }
        Student savedStudent = studentRepo.getById(id);
        StudentResponse response = new Converter().studentToStudentResponse(savedStudent);
        return response;
    }

    public String updateStudent(int id, String newSection) {
        if(!studentRepo.existsById(id)){
            return "student not exist !";
        }
        Student student = studentRepo.getById(id);
        student.setSection(newSection);

        return "student updated successful.";
    }
}
