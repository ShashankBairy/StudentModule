package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.StateEntity;

public interface StateRepository extends JpaRepository<StateEntity, Integer> {

}
