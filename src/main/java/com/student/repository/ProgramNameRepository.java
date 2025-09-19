package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.ProgramNameEntity;

public interface ProgramNameRepository extends JpaRepository<ProgramNameEntity, Integer> {

}
