package com.tnsif.studentservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.studentservice.entity.Student;
import com.tnsif.studentservice.repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // Get all students
    public List<Student> listAll() {
        return repo.findAll();
    }

    // Save new student
    public void save(Student s) {
        repo.save(s);
    }

    // Get specific student
    public Student get(Integer sid) {
        return repo.findById(sid).get();
    }

    // Delete student
    public void delete(Integer sid) {
        repo.deleteById(sid);
    }

    // Update student
    public void update(Student s) {
        repo.save(s);
    }
}
