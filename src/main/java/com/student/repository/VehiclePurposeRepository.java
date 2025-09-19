package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.VehiclePurposeEntity;

public interface VehiclePurposeRepository extends JpaRepository<VehiclePurposeEntity, Integer> {

}
