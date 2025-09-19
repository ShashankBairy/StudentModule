package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.VehicleDriverEntity;

public interface VehicleDriverRepository extends JpaRepository<VehicleDriverEntity, Integer>{

}
