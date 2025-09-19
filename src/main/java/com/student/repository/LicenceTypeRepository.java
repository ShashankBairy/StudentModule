package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.LicenceTypeEntity;

public interface LicenceTypeRepository extends JpaRepository<LicenceTypeEntity, Integer> {

}
