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

@Table(name ="route_stops", schema="sce_fleet_mgmt")
public class RouteStopsEntity {
	
	@Id
	@Column(name="stop_id")
	private int stopId;
	
	@Column(name="stop_name")
	private String stopName;
	
	private String distance;
	
	@Column(name="is_active")
	private int isActive;
	
	@ManyToOne
	@JoinColumn(name="route_info_id")
	private RouteInfoEntity routeInfo;
	
	
	

}
