package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.DistrictEntity;

public interface DistrictRepository extends JpaRepository<DistrictEntity, Integer> {

}
