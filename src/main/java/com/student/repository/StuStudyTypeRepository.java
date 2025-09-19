package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.entity.StuStudyTypeEntity;

public interface StuStudyTypeRepository extends JpaRepository<StuStudyTypeEntity, Integer> {

}
