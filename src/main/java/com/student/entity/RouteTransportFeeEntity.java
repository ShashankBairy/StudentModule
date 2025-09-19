package com.student.entity;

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

@Table(name="sce_route_transport_fee", schema="sce_fleet_mgmt")
public class RouteTransportFeeEntity {
	
	@Id
	@Column(name="route_transport_fee_id")
	private int routeTransportFeeId;
	
	@Column(name="total_distance")
	private int totalDistance;
	
	private int amount;
	
	private String status;
	
	@Column(name="is_active")
	private int isActive;
	
	@ManyToOne
	@JoinColumn(name="acdc_year_id")
	private AcademicYearEntity academicYear;
	
	@ManyToOne
	@JoinColumn(name="cmps_id")
	private CampusEntity campus;
	
	@ManyToOne
	@JoinColumn(name="class_id")
	private StudentClassEntity studentClass;
	
	@ManyToOne
	@JoinColumn(name="transport_range_id")
	private TransportRangeEntity transportRange;

}
