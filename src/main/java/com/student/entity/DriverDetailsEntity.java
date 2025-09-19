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

@Table(name="driver_detls", schema="sce_fleet_mgmt")
public class DriverDetailsEntity {
	
	@Id
	@Column(name="driver_id")
	private int driverId;
	
	@Column(name="licence_no")
	private String licenceNo;
	
	private int experience;
	
	@Column(name="licence_exp_date")
	private Date licenceExpDate;
	
	@Column(name="badge_no")
	private String badgeNo;
	
	@Column(name="badge_exp_date")
	private Date badgeExpDate;
	
	@Column(name="is_active")
	private int isActive;
	
	@OneToOne
	@JoinColumn(name="cmps_id")
	private CampusEntity campus;
	
	@ManyToOne
	@JoinColumn(name="licence_type_id")
	private LicenceTypeEntity licenceType;
	
	@OneToOne
	@JoinColumn(name="emp_id")
	private EmployeeEntity employee;
	
	

}
