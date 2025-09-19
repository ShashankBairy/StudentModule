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

@Table(name="sce_table_size", schema="sce_fleet_mgmt")
public class TyreSizeEntity {
	
	@Id
	@Column(name="tyre_size_id")
	private int tyreSizeId;
	
	@Column(name="size_name")
	private String sizeName;
	
	@Column(name="is_active")
	private int isActive;

}
