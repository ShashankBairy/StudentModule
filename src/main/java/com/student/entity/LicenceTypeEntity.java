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
@Table(name="sce_licence_type", schema="sce_fleet_mgmt")
public class LicenceTypeEntity {
	
	@Id
	@Column(name="licence_type_id")
	private int licenceTypeId;
	
	@Column(name="short_code")
	private String shortCode;
	
	@Column(name="licence_name")
	private String licenceName;
	
	@Column(name="is_active")
	private int isActive;

}
