package com.ktab.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.ktab.dto.DegreeDTO;
import com.ktab.dto.QuestionWithAnswersDTO;
import com.ktab.model.Answers;
import com.ktab.repo.AnswerRepository;

@Service
public class AnswersService extends AbstractService<Answers, AnswerRepository>{
	
	public DegreeDTO check(List<QuestionWithAnswersDTO> quizResult) {
		int result=0;
		List<String> correctAnswers=new ArrayList<>();
		for(QuestionWithAnswersDTO q:quizResult) {
			if(findByFlagAndQuestion_Id(q.id()).get(0).getAnswer().equals(q.answers().get(0))) {
				result++;
			}
			correctAnswers.add(q.answers().get(0));
		}
		return new DegreeDTO(result, correctAnswers);	
	}
	@Cacheable(value = "quizCache", key = "#questionId")
	public List<Answers> findByFlagAndQuestion_Id(Long questionId){
		return repo.findByFlagAndQuestion_Id(true, questionId);
	}
	@Override
	@CacheEvict(value = "quizCache", key = "#entity.question.id")
	public Answers insert(Answers entity) {
		return super.insert(entity);
	}
	@Override
	@CacheEvict(value = "quizCache", key = "#entity.question.id")
	public void delete(Answers entity) {
		super.delete(entity);
	}
	@Override
	@CacheEvict(value = "quizCache", key = "#entity.question.id")
	public Answers update(Answers entity) {
		return super.update(entity);
	}

}
