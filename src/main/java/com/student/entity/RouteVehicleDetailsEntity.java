package com.student.entity;

import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="sce_route_vehicle_detls", schema="sce_fleet_mgmt")
public class RouteVehicleDetailsEntity {
	
	@Id
	@Column(name="route_vehicle_id")
	private int routeVehicleId;
	
	@Column(name="vehicle_reg_id")
	private int vehicleRegId;
	
	@Column(name="from_time")
	private LocalTime fromTime;
	
	@Column(name="to_time")
	private LocalTime toTime;
	
	@Column(name="is_active")
	private int isActive;
	
	@ManyToOne
	@JoinColumn(name="acdc_year_id")
	private AcademicYearEntity academicYear;
	
	@ManyToOne
	@JoinColumn(name="route_info_id")
	private RouteInfoEntity routeInfo;
	
	

}
