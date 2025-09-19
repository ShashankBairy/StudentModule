package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.MakeEntity;

public interface MakeRepository extends JpaRepository<MakeEntity, Integer>{

}
