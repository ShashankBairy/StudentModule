package com.student.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="sce_vehicle_driver", schema="sce_fleet_mgmt")
public class VehicleDriverEntity {
	
	@Id
	@Column(name="vehicle_driver_id")
	private int vehicleDriverId;
	
	@Column(name="date_of_assign")
	private Date dateOfAssign;
	
	@Column(name="is_active")
	private int isActive;
	
	@OneToOne
	@JoinColumn(name="vehicle_reg_id")
	private VehicleRegistrationEntity vehicleRegistration;
	
	@ManyToOne
	@JoinColumn(name="driver_id")
	private DriverDetailsEntity driverDetails;

}
