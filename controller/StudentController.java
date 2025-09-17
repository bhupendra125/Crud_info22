package com.example.RestfullApi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RestfullApi.Dto.StudentDTO;

@RestController
public class StudentController {
	
	@GetMapping("/Student")
	public StudentDTO getSrtudentDetails() {
		StudentDTO studentDTO = new StudentDTO(1L, "Amit", "amit@gail.com");
		return studentDTO;
	}

}
