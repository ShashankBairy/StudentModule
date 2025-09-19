package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.StreamEntity;

public interface StreamRepository extends JpaRepository<StreamEntity, Integer> {

}
