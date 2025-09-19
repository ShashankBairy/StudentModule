package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.CampusSchoolTypeEntity;

public interface CampusSchoolTypeRepository extends JpaRepository<CampusSchoolTypeEntity, Integer> {

}
