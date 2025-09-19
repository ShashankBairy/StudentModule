package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.TransportStatusEntity;

public interface TransportStatusRepository extends JpaRepository<TransportStatusEntity, Integer> {

}
