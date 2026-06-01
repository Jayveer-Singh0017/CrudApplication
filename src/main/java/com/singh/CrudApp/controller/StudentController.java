package com.singh.CrudApp.controller;

import com.singh.CrudApp.dto.StudentResponse;
import com.singh.CrudApp.model.Student;
import com.singh.CrudApp.service.StudentService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/add")
    public ResponseEntity addStudent(@RequestBody Student student){
        String response = studentService.addStudent(student);
        return new ResponseEntity(response, HttpStatus.CREATED);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity getStudent(@PathVariable("id") int id){
        StudentResponse studentResponse = studentService.getStudent(id);
        return new ResponseEntity(studentResponse,HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity updateStudent(@RequestParam("id") int id, String section){
        String response = studentService.updateStudent(id,section);

        return new ResponseEntity(response,HttpStatus.NO_CONTENT);
    }
}
