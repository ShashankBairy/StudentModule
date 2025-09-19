package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.VehicleTypeEntity;

public interface VehicleTypeRepository extends JpaRepository<VehicleTypeEntity, Integer> {

}
