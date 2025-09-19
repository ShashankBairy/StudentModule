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

@Table(name="sce_stud_tranport_type", schema="sce_student")
public class StuTransportTypeEntity {
	
	@Id
	@Column(name="stud_transport_type_id")
	private int studTransportTypeId;
	
	@Column(name="trans_type")
	private String transportType;
	
	@Column(name="is_active")
	private int isActive;
	

}
