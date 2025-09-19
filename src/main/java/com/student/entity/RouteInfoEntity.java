package com.student.entity;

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

@Table(name="sce_route_info", schema="sce_fleet_mgmt")
public class RouteInfoEntity {
	
	@Id
	@Column(name="route_info_id")
	private int routeInfoId;
	
	@Column(name="route_name")
	private String routeName;
	
	@Column(name="from_location")
	private String fromLocation;
	
	@Column(name="to_location")
	private String toLocation;
	
	private int distance;
	
	@Column(name="is_active")
	private int isActive;
	
	@ManyToOne
	@JoinColumn(name="cmps_id", referencedColumnName="branch_id")
	private CampusEntity campus;
	
	@OneToOne
	@JoinColumn(name="trans_range_id")
	private TransportRangeEntity transportRange;
	
	
	
	
	
	

}
