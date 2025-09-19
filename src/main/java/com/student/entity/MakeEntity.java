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

@Table(name="make", schema="sce_fleet_mgmt")
public class MakeEntity {
	
	@Id
	@Column(name="make_id")
	private int makeId;
	
	@Column(name="make_name")
	private String makeName;
	
	@Column(name="attach_type_id")
	private int attachTypeId;
	
	@Column(name="is_active")
	private int isActive;

}
