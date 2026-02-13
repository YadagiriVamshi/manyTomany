package com.example.demo.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.StudentRepo;
import com.example.demo.entity.StudentEntity1;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repository;

    public void deleteStudent(int id) {
    	repository.deleteById(id);
    }
}