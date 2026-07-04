package com.ktab.services;

import java.util.List;

import org.springframework.stereotype.Service; 

import com.ktab.model.Subjects;
import com.ktab.repo.SubjectRepository;

@Service
public class SubjectsService extends AbstractService<Subjects, SubjectRepository>{
	public List<Subjects> findByStudyType(String studyType){
		return repo.findByStudyType(studyType);
	}
}