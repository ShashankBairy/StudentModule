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
@Table(name="sce_vehicle_type", schema="sce_fleet_mgmt")
public class VehicleTypeEntity {
	
	@Id
	@Column(name="vehicle_type_id")
	private int vehicleTypeId;
	
	@Column(name="short_coode")
	private String shortCode;
	
	private String name;
	
	@Column(name="is_active")
	private int isActive;

}
