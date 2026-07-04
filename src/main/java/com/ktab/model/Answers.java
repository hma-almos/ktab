package com.ktab.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "answers")
public class Answers extends AbstractModel{
	@ManyToOne
	@JoinColumn(name = "question_id")
	private Questions question;
	private String answer;
	private boolean flag;
	public Answers() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Answers(Long id, Questions question, String answer, boolean flag) {
		super(id);
		this.question = question;
		this.answer = answer;
		this.flag = flag;
	}
	public Questions getQuestion() {
		return question;
	}
	public void setQuestion(Questions question) {
		this.question = question;
	}
	public String getAnswer() {
		return answer;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
	}
	public boolean isFlag() {
		return flag;
	}
	public void setFlag(boolean flag) {
		this.flag = flag;
	}
}
