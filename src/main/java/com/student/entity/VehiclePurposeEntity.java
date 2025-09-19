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

@Table(name="sce_vehicle_purpose", schema="sce_fleet_mgmt")
public class VehiclePurposeEntity {

	@Id
	@Column(name="purpose_id")
	private int purposeId;
	
	@Column(name="short_code")
	private String shortCode;
	
	@Column(name="purpose_name")
	private String purposeName;
	
	@Column(name="is_active")
	private int isActive;
	
	
}
