package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.StudentService;
import com.example.demo.entity.StudentEntity1;

@RestController
public class StudentController {
	@Autowired
	private StudentService service;
	@DeleteMapping("delete/{id}")
	public String delete(@PathVariable int id) {
		service.deleteStudent(id);
		return "done";
		
	}

}
