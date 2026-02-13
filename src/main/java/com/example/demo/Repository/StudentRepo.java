package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.StudentEntity1;
public interface StudentRepo extends JpaRepository<StudentEntity1, Integer> {

}
