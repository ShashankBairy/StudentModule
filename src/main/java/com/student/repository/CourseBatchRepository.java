package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.CourseBatchEntity;

public interface CourseBatchRepository extends JpaRepository<CourseBatchEntity, Integer> {

}
