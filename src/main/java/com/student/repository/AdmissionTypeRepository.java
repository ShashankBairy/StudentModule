package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.AdmissionTypeEntity;

public interface AdmissionTypeRepository extends JpaRepository<AdmissionTypeEntity, Integer> {

}
