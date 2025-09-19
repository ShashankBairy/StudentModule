package com.student.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor

@Table(name="sce_stud_transport_detl", schema="sce-student")
public class StuTransportDetailsEntity {
	
	@Id
	@Column(name="stud_route_id")
	private int studentRouteId;
	
	@OneToOne
	@JoinColumn(name="acdc_year_id")
	private AcademicYearEntity academicYear;
	
	@OneToOne
	@JoinColumn(name="stud_adms_id")
	private StuAcademicDetailsEntity stuAcademicDetails;
	
	@OneToOne
	@JoinColumn(name="route_info_id")
	private RouteInfoEntity routeInfo;
	
	@OneToOne
	@JoinColumn(name="route_transport_fee_id")
	private RouteTransportFeeEntity routeTransportFee;
	
	@OneToOne
	@JoinColumn(name="route_stops_id")
	private RouteStopsEntity routeStops;
	
	@OneToOne
	@JoinColumn(name="stu_transport_type_id")
	private StuTransportTypeEntity stuTransportType;
	
	@Column(name="is_active")
	private int isActive;
	
	

}
