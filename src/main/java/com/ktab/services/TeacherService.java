package com.ktab.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ktab.dto.RatingDTO;
import com.ktab.model.City;
import com.ktab.model.Rate;
import com.ktab.model.Subjects;
import com.ktab.model.Teachers;
import com.ktab.repo.TeachersRepository;

@Service
public class TeacherService extends AbstractService<Teachers, TeachersRepository>{
	@Autowired private CityService cityService;
	@Autowired private SubjectsService subjectService;
	@Autowired private RateService rateService;

	public List<Teachers> findByCity(String cityName, Long subjectID){
		City city=null;
		Subjects subject=null;
		if(cityName!=null)
			city=cityService.findByName(cityName);
		if(subjectID!=null)
			subject=subjectService.getByID(subjectID);
		if(city!=null&&subject==null)
			return repo.findByCity(city);
		if(city==null&&subject!=null)
			return repo.findBySubjects_Id(subject.getId());
		if(city!=null&&subject!=null)
			return repo.findByCityAndSubject(city,subject.getId());
		return repo.findAll();
	}
	public void rate(RatingDTO rate,Long id) {
		Teachers teacher=repo.findById(id).orElse(null);
		Rate oldRate=teacher.getRate();
		if(oldRate==null) {
			oldRate=rateService.insert(new Rate(null,0f,0f,0f,0f,0));
			teacher.setRate(oldRate);
			repo.save(teacher);
		}
		int oldCount=oldRate.getPepoleCount();
		oldRate.setPepoleCount(oldRate.getPepoleCount()+1);
		
		oldRate.setAttitudeRate(calculateNewAverage(oldRate.getAttitudeRate(), rate.attitudeRate(), oldCount, oldRate.getPepoleCount()));
	    oldRate.setCameraRate(calculateNewAverage(oldRate.getCameraRate(), rate.cameraRate(), oldCount, oldRate.getPepoleCount()));
	    oldRate.setExplanationRate(calculateNewAverage(oldRate.getExplanationRate(), rate.explanationRate(), oldCount, oldRate.getPepoleCount()));
	    oldRate.setVoiceRate(calculateNewAverage(oldRate.getVoiceRate(), rate.voiceRate(), oldCount, oldRate.getPepoleCount()));
	    
	    rateService.update(oldRate);
	}
	private float calculateNewAverage(float oldAvg, float newVal, int oldCount, int newCount) {
	    return ((oldAvg * oldCount) + newVal) / newCount;
	}
}