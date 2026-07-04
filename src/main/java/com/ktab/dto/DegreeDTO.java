package com.ktab.dto;

import java.util.List;

public record DegreeDTO(
			int degree,
			List<String> correctAnswers
		) {

}
