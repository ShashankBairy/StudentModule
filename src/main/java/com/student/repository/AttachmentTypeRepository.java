package com.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.entity.AttachmentTypeEntity;

public interface AttachmentTypeRepository extends JpaRepository<AttachmentTypeEntity, Integer> {

}
