package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.entity.QuotaEntity;

@Repository
public interface QuotaRepository extends JpaRepository<QuotaEntity, Integer> {

}
