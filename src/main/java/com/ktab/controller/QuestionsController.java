package com.ktab.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ktab.services.QuestionsService;
import com.ktab.dto.QuestionWithAnswersDTO;
import com.ktab.enums.QuestionsType;
import com.ktab.model.Questions;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
//@CrossOrigin(origins = "http://localhost:3000")

public class QuestionsController {
	@Autowired private QuestionsService service;
	
	@GetMapping("/mcq")
	public List<QuestionWithAnswersDTO> getMCQ(@RequestParam Integer subject,@RequestParam(required = false) Integer chapterNum){
		return service.getQuizData(subject,QuestionsType.MCQ,chapterNum);
	}
	@GetMapping("/qa")
	public List<QuestionWithAnswersDTO> getQuestions(@RequestParam Integer subject,@RequestParam(required = false) Integer chapterNum){
		return service.getQuizData(subject,QuestionsType.QA,chapterNum);
	}
	@GetMapping("/show")
	public List<QuestionWithAnswersDTO> showQuestions(@RequestParam Integer subject,@RequestParam(required = false) Integer chapterNum){
		return service.getQuizData(subject,QuestionsType.SHOW,chapterNum);
	}
}
