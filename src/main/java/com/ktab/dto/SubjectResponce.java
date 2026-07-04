package com.ktab.dto;

import java.util.Set;

import com.ktab.model.Teachers;

public record SubjectResponce(
		int id,
		 Set<Teachers> teachers,
		 String name,
		 int chaptersCount,
		 String studyType
		 ) {
	 
}
