package com.ktab.services;

import org.springframework.stereotype.Service;

import com.ktab.model.City;
import com.ktab.repo.CityRepository;

@Service
public class CityService extends AbstractService<City, CityRepository>{
	public City findByName(String cityName) {
		return repo.findByCityName(cityName);
	}
}