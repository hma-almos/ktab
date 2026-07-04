package com.ktab.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ktab.dto.RatingDTO;
import com.ktab.model.Teachers;
import com.ktab.services.TeacherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/teachers")
//@CrossOrigin(origins = "http://localhost:3000")
public class TeacherController {
	@Autowired private TeacherService service;
	
	@GetMapping("/all")
	public List<Teachers> getTeachers(@RequestParam(required = false) String cityName,@RequestParam(required = false) Long subjectID) {
		return service.findByCity(cityName,subjectID);
	}
	@PostMapping("/rate")
	public void rateTeachers(@RequestBody RatingDTO rate,@RequestParam Long teacherId) {
		service.rate(rate, teacherId);
	}
	
}
