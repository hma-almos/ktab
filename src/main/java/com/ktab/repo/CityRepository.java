package com.ktab.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ktab.model.City;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {
	City findByCityName(String cityName);
}