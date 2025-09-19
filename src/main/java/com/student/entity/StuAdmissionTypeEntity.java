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

@Table(name="sce_adms_type",schema="sce_student")
public class StuAdmissionTypeEntity {
	
	@Id
	@Column(name="adms_type_id")
	private int admissionTypeId;
	
	@Column(name="adms_type_name")
	private String stuAdmissionTypeName;

}
