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

@Table(name="sce_trans_range", schema="sce_fleet_mgmt")
public class TransportRangeEntity {
	
	@Id
	@Column(name="trans_range_id")
	private int transportRangeId;
	
	@Column(name="trans_range_km")
	private String transportRangeKm;
	
	@Column(name="short_code")
	private String shortCode;

}
