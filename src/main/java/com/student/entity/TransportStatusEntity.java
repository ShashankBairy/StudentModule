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

@Table(name="sce_status", schema="sce_fleet_mgmt")
public class TransportStatusEntity {
	
	@Id
	@Column(name="status_id")
	private int statusId;
	
	@Column(name="short_code")
	private String shortCode;
	
	@Column(name="status_name")
	private String statusName;
	
	@Column(name="is_active")
	private int isActive;

}
