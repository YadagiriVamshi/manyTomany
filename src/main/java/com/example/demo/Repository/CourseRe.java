package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.CourseEntity;

public interface CourseRe extends JpaRepository<CourseEntity, Integer> {

}
