package com.student.entity;

import java.time.LocalDate;

import org.hibernate.annotations.Immutable;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Immutable
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="sce_student_profile", schema ="sce_student")
public class StudentProfileView {

	@Id
	@Column(name="stud_adms_no")
	private String studentAdmissionNo;
	
	@Column(name="full_name")
	private String fullName;
	
	@Column(name="gender_name")
	private String gender;
	
	@Column(name="class_name")
	private String className;
	
	@Column(name="orientation_name")
	private String orientationName;
	
	@Column(name="section_name")
	private String sectionName;
	
	@Column(name="adms_type_name")
	private String admissionType;
	
	@Column(name="stud_type")
	private String studentResType;
	
	@Column(name="status_type")
	private String studentStatus;
	
	@Column(name="food_type")
	private String foodType;
	
	@Column(name="religion_type")
	private String religion;
	
	@Column(name="caste_type")
	private String caste;
	
	@Column(name="mobile_no")
	private Integer mobileNo;
	
	@Column(name="email")
	private String email;
	
	private LocalDate dob;
	
	@Column(name="blood_group_name")
	private String studentBloodGroup;
	
	
	
}
