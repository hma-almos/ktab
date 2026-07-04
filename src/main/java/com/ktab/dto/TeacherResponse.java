package com.ktab.dto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.ktab.model.Subjects;

public record TeacherResponse(
		int id,
		 Set<Subjects> subjects,
		 String name,
		 String city,
		 float cost,
		 String youtubeChannel,
		 RatingDTO rate
	) {}