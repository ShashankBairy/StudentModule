package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.CityEntity;

public interface CityRepository extends JpaRepository<CityEntity, Integer> {

}
