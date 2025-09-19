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

@Table(name="sce_vehicle_colour", schema="sce_fleet_mgmt")
public class VehicleColourEntity {
	
	@Id
	@Column(name="vehicle_colour_id")
	private int vehicleColourId;
	
	@Column(name="short_code")
	private String shortCode;
	
	@Column(name="colour_name")
	private String colourName;
	
	@Column(name="is_active")
	private int isActive;
	
	

}
