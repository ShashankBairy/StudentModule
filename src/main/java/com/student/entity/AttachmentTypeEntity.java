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

@Table(name="attachment_type", schema="sce_fleet_mgmt")
public class AttachmentTypeEntity {
	
	@Id
	@Column(name="attach_type_id")
	private int attachTypeId;
	
	@Column(name="short_code")
	private String shortCode;
	
	@Column(name="attach_type_name")
	private String attachTypeName;
	
	@Column(name="is_active")
	private int isActive;
	

}
