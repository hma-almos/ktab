package com.ktab.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "teachers")
public class Teachers extends AbstractModel{
	@ManyToMany
    @JoinTable(
      name = "teacher_subject", 
      joinColumns = @JoinColumn(name = "teacher_id"), 
      inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private Set<Subjects> subjects = new HashSet<>();
	private String name;
	private String phoneNum;
	@ManyToOne
	@JoinColumn(name = "city_id")
	private City city;
	private float cost;
	private String youtubeChannel;
	
	@JoinColumn(name = "rate_id")
	@OneToOne
    private Rate rate;
	
	public Teachers() {
		super();
	}

	public Teachers(Long id, Set<Subjects> subjects, String name, String phoneNum, City city, float cost,
			String youtubeChannel, Rate rate) {
		super(id);
		this.subjects = subjects;
		this.name = name;
		this.phoneNum = phoneNum;
		this.city = city;
		this.cost = cost;
		this.youtubeChannel = youtubeChannel;
		this.rate = rate;
	}

	public Set<Subjects> getSubjects() {
		return subjects;
	}

	public void setSubjects(Set<Subjects> subjects) {
		this.subjects = subjects;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoneNum() {
		return phoneNum;
	}

	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}

	public City getCity() {
		return city;
	}

	public void setCity(City city) {
		this.city = city;
	}

	public float getCost() {
		return cost;
	}

	public void setCost(float cost) {
		this.cost = cost;
	}

	public String getYoutubeChannel() {
		return youtubeChannel;
	}

	public void setYoutubeChannel(String youtubeChannel) {
		this.youtubeChannel = youtubeChannel;
	}

	public Rate getRate() {
		return rate;
	}

	public void setRate(Rate rate) {
		this.rate = rate;
	}
}
