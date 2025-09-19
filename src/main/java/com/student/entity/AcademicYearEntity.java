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

@Table(name="acdc_year", schema="sce_application")
public class AcademicYearEntity {
	
	@Id
	@Column(name="acdc_year_id")
	private int academicYearId;
	
    private int year;
    
    @Column(name = "acdc_year")
    private String academicYear;
	

}
