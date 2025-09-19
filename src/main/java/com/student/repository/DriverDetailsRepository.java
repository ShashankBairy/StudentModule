package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.DriverDetailsEntity;

public interface DriverDetailsRepository extends JpaRepository<DriverDetailsEntity, Integer> {

}
