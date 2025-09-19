package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {

}
