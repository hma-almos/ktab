package com.ktab.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="rate")
public class Rate extends AbstractModel{
	private float voiceRate;
	private float explanationRate;
	private float cameraRate;
	private float attitudeRate;
	private int pepoleCount;
	
	public Rate(){}
	public Rate(Long id, float voiceRate, float explanationRate, float cameraRate, float attitudeRate, int pepoleCount) {
		super(id);
		this.voiceRate = voiceRate;
		this.explanationRate = explanationRate;
		this.cameraRate = cameraRate;
		this.attitudeRate = attitudeRate;
		this.pepoleCount = pepoleCount;
	}
	public float getVoiceRate() {
		return voiceRate;
	}
	public void setVoiceRate(float voiceRate) {
		this.voiceRate = voiceRate;
	}
	public float getExplanationRate() {
		return explanationRate;
	}
	public void setExplanationRate(float explanationRate) {
		this.explanationRate = explanationRate;
	}
	public float getCameraRate() {
		return cameraRate;
	}
	public void setCameraRate(float cameraRate) {
		this.cameraRate = cameraRate;
	}
	public float getAttitudeRate() {
		return attitudeRate;
	}
	public void setAttitudeRate(float attitudeRate) {
		this.attitudeRate = attitudeRate;
	}
	public int getPepoleCount() {
		return pepoleCount;
	}
	public void setPepoleCount(int pepoleCount) {
		this.pepoleCount = pepoleCount;
	}
}
