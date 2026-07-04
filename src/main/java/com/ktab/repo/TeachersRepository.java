package com.ktab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ktab.model.City;
import com.ktab.model.Teachers;

@Repository
public interface TeachersRepository extends JpaRepository<Teachers, Long> {
    List<Teachers> findBySubjects_Id(Long subjectId);
    List<Teachers> findByCity(City city);    
    @Query("SELECT t FROM Teachers t JOIN t.subjects s WHERE t.city = :city AND s.id = :subjectId")
    List<Teachers> findByCityAndSubject(@Param("city") City city, @Param("subjectId") Long subjectId);
}