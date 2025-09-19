package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.StudentTypeEntity;

public interface StudentTypeRepository extends JpaRepository<StudentTypeEntity, Integer> {

}
