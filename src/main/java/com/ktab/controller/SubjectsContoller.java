package com.ktab.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ktab.model.Subjects;
import com.ktab.services.SubjectsService;

@RestController
@RequestMapping("/api/subjects")
//@CrossOrigin(origins = "http://localhost:3000")
public class SubjectsContoller {
	@Autowired private SubjectsService service;
	
	@GetMapping("/home")
	public List<Subjects> getSubjectsByType(@RequestParam String studyType){
		return service.findByStudyType(studyType);
	}
	
}
