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
@Table(name="sce_stud_type" , schema = "sce_student")
public class StuStudyTypeEntity {
	
	@Id
	private int stud_type_id;
	private String stud_type;

}