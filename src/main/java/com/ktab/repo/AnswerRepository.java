package com.ktab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ktab.model.Answers;

@Repository
public interface AnswerRepository extends JpaRepository<Answers, Long> {
	List<Answers> findByFlagAndQuestion_Id(boolean flag, Long questionId);
}