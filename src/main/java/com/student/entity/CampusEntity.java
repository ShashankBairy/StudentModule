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

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sce_cmps", schema = "sce_campus")
public class CampusEntity {

	@Id
	@Column(name = "cmps_id")
	private int campusId;

	@Column(name = "cmps_name")
	private String campusName;

	@ManyToOne
	@JoinColumn(name = "city_id")
	private CityEntity city;

	@ManyToOne
	@JoinColumn(name = "state_id")
	private StateEntity state;

	@ManyToOne
	@JoinColumn(name = "zone_id")
	private ZoneEntity zone;

}

