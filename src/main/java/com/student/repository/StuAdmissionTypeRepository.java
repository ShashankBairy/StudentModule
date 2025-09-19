package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.StuAdmissionTypeEntity;

public interface StuAdmissionTypeRepository extends JpaRepository<StuAdmissionTypeEntity, Integer> {

}
