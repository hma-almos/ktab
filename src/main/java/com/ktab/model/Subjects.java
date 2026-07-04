package com.ktab.model;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "subjects")
public class Subjects extends AbstractModel{
	@ManyToMany(mappedBy = "subjects")
	@JsonIgnore 
	private Set<Teachers> teachers;
	private String name;
	private int chaptersCount;
	private String studyType;
	public Subjects() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Subjects(Long id, Set<Teachers> teachers, String name, int chaptersCount, String studyType) {
		super(id);
		this.teachers = teachers;
		this.name = name;
		this.chaptersCount = chaptersCount;
		this.studyType = studyType;
	}
	public Set<Teachers> getTeachers() {
		return teachers;
	}
	public void setTeachers(Set<Teachers> teachers) {
		this.teachers = teachers;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getChaptersCount() {
		return chaptersCount;
	}
	public void setChaptersCount(int chaptersCount) {
		this.chaptersCount = chaptersCount;
	}
	public String getStudyType() {
		return studyType;
	}
	public void setStudyType(String studyType) {
		this.studyType = studyType;
	}

	
}
