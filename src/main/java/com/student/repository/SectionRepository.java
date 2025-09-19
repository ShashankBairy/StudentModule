package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.SectionEntity;

public interface SectionRepository extends JpaRepository<SectionEntity, Integer> {

}
