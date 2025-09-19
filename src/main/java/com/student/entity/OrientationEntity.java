package com.student.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sce_orientation" , schema = "sce_student")
public class OrientationEntity {
	
	@Id
	private int orientation_id;
	private String orientation_type;
}
