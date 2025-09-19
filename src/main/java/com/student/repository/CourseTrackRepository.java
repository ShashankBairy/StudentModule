package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.CourseTrackEntity;

public interface CourseTrackRepository extends JpaRepository<CourseTrackEntity, Integer> {

}
