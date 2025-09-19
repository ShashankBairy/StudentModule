package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.RouteStopsEntity;

public interface RouteStopsRepository extends JpaRepository<RouteStopsEntity, Integer> {

}
