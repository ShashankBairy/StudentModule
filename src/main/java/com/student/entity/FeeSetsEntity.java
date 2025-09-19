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
@Table(name="sce_fee_sets" , schema = "sce_course")
public class FeeSetsEntity {
	
	@Id
	private int fee_set_id;
	private String set_name;
}
