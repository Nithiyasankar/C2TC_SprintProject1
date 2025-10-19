package com.tnsif.studentservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.tnsif.studentservice.entity.Student;
import com.tnsif.studentservice.service.StudentService;
import jakarta.persistence.NoResultException;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController

public class StudentController {

    @Autowired
    private StudentService s;

    @GetMapping("/studentservice")
    public List<Student> list() {
        return s.listAll();
    }

    @PostMapping("/studentservice")
    public void add(@RequestBody Student s1) {
        s.save(s1);
    }

    @GetMapping("/studentservice/{id}")
    public ResponseEntity<Student> get(@PathVariable Integer id) {
        try {
            Student s2 = s.get(id);
            return new ResponseEntity<Student>(s2, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<Student>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/studentservice/{id}")
    public void delete(@PathVariable Integer id) {
        s.delete(id);
    }

    @PutMapping("/studentservice/{id}")
    public ResponseEntity<Student> update(@PathVariable Integer id, @RequestBody Student update_s) {
        try {
            Student exist_s = s.get(id);
            update_s.setS_id(exist_s.getS_id()); 
            s.update(update_s); 
            return new ResponseEntity<Student>(update_s, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<Student>(HttpStatus.NOT_FOUND);
        }
    }

}
