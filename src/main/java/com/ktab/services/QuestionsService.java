package com.ktab.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ktab.dto.AnswerDTO;
import com.ktab.dto.QuestionWithAnswersDTO;
import com.ktab.enums.QuestionsType;
import com.ktab.model.Questions;
import com.ktab.repo.QuestionsRepository;

@Service
public class QuestionsService extends AbstractService<Questions, QuestionsRepository>{
	
	public List<QuestionWithAnswersDTO> getQuizData(Integer subjectId,QuestionsType type, Integer chapterNum) {
		List<Questions> questions;
		if(chapterNum==null)
			questions = repo.findRandomQuestionsBySubject(subjectId);
		else
			questions = repo.findRandomQuestionsBySubjectAndChapter(subjectId,chapterNum);

	    
	    return questions.stream().map(q -> {
	        // If the question has no answers in the DB, we send null for the answers field
	        List<String> answerList = null;
	        
	        if (type.equals(QuestionsType.MCQ)) {
	            answerList = q.getAnswers().stream()
	                .map(a -> a.getAnswer())
	                .toList();
	        }
	        else if(type.equals(QuestionsType.SHOW)) {
	            answerList = q.getAnswers().stream()
	                    .filter(a -> a.isFlag())
	                    .map(a -> a.getAnswer())
	                    .toList();
	        }
	        return new QuestionWithAnswersDTO(
	            q.getId(),
	            q.getQuestion(),
	            q.getChapterNum(),
	            answerList // This will be null for "Question answer" type questions
	        );
	    }).toList();
	}
}