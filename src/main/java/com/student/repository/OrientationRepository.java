package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.OrientationEntity;

public interface OrientationRepository extends JpaRepository<OrientationEntity, Integer> {

}
