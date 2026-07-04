package com.ktab.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ktab.model.City;
import com.ktab.model.Rate;

@Repository
public interface RateRepository extends JpaRepository<Rate, Long> {
	
}