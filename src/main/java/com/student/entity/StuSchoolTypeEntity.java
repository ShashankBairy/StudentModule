package com.student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="sce_school_type", schema="sce_campus")
public class StuSchoolTypeEntity {

	@Id
	@Column(name="school_type_id")
	private int schoolTypeId;
	
	@Column(name="school_type_name")
	private String schoolType;
}
