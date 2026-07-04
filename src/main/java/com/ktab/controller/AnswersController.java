package com.ktab.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ktab.dto.DegreeDTO;
import com.ktab.dto.QuestionWithAnswersDTO;
import com.ktab.model.Answers;
import com.ktab.services.AnswersService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/check")
//@CrossOrigin(origins = "http://localhost:3000")

public class AnswersController {
	@Autowired private AnswersService service;
	
	@PostMapping("/answers")
	public DegreeDTO postMethodName(@RequestBody List<QuestionWithAnswersDTO> quizResult) {
		return service.check(quizResult);
	}
	
}
