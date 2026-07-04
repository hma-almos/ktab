package com.ktab.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "questions")
public class Questions extends AbstractModel{
	@ManyToOne
	@JoinColumn(name = "subject_id")
	private Subjects subject;
	private String question;
	@OneToMany(mappedBy = "question", cascade = CascadeType.ALL)
	private List<Answers> answers;
	private String years;
	private int chapterNum;
	
	public Questions() {}
	public Questions(Long id, Subjects subject, String question, List<Answers> answers, String years, int chapterNum) {
		super(id);
		this.subject = subject;
		this.question = question;
		this.answers = answers;
		this.years = years;
		this.chapterNum = chapterNum;
	}
	public Subjects getSubject() {
		return subject;
	}
	public void setSubject(Subjects subject) {
		this.subject = subject;
	}
	public String getQuestion() {
		return question;
	}
	public void setQuestion(String question) {
		this.question = question;
	}
	public List<Answers> getAnswers() {
		return answers;
	}
	public void setAnswers(List<Answers> answers) {
		this.answers = answers;
	}
	public String getYears() {
		return years;
	}
	public void setYears(String years) {
		this.years = years;
	}
	public int getChapterNum() {
		return chapterNum;
	}
	public void setChapterNum(int chapterNum) {
		this.chapterNum = chapterNum;
	}
}
