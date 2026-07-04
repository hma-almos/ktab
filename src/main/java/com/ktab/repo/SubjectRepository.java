package com.ktab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ktab.model.Subjects;

@Repository
public interface SubjectRepository extends JpaRepository<Subjects, Long> {
	public List<Subjects> findByStudyType(String studyType);
}