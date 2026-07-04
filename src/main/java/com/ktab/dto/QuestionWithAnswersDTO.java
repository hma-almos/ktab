package com.ktab.dto;

import java.util.List;

public record QuestionWithAnswersDTO(
	    Long id, 
	    String question, 
	    int chapterNum,
	    List<String> answers
	) {}