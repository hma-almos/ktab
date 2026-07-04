package com.ktab.repo;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ktab.model.Questions;

@Repository
public interface QuestionsRepository extends JpaRepository<Questions, Long> {
	@Query(value = "SELECT * FROM questions WHERE subject_id = :subjectId ORDER BY RAND() LIMIT 100", nativeQuery = true)
    List<Questions> findRandomQuestionsBySubject(@Param("subjectId") Integer subjectId);
	@Query(value = "SELECT * FROM questions WHERE subject_id = :subjectId AND chapter_num = :chpterNum ORDER BY RAND() LIMIT 100", nativeQuery = true)
    List<Questions> findRandomQuestionsBySubjectAndChapter(@Param("subjectId") Integer subjectId,@Param("chpterNum")Integer chpterNum);
}