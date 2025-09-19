package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.StudentClassEntity;

public interface StudentClassRepository extends JpaRepository<StudentClassEntity, Integer> {

}
