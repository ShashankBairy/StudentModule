package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.VehicleRegistrationEntity;

public interface VehicleRegistrationRepository extends JpaRepository<VehicleRegistrationEntity, Integer> {

}
