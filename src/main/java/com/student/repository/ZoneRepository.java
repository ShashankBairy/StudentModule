package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.ZoneEntity;

public interface ZoneRepository extends JpaRepository<ZoneEntity, Integer> {

}
