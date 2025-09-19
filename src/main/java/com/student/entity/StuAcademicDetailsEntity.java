package com.student.entity;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "sce_stud_acdc_detl", schema = "sce_student")
public class StuAcademicDetailsEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int stud_adms_id;
	@Column(name = "stud_adms_no",unique = true, nullable = false) 
	private String studAdmsNo;
	private String ht_no;
	private String first_name;
	private String last_name;
	private LocalDate adms_date;
	private int created_by;
	private LocalDate doj;
	private Integer orientation_id;
	@Column(name = "orientation_batch_id")
	private int orientation_batch_id;
	@Column(name = "pre_school_name")
	private String pre_school_name;
	private String admission_referred_by;
	private String score_app_no;
	private int score_marks;
	private Date orientation_date;
	private int additional_orientation_fee;
	private Date app_sale_date;
	private Date app_conf_date;
//	private int is_active;
	private String apaar_no;
	private String annexure_path;
	private int[] lang_id;
	private String photo_path;

	@ManyToOne
	@JoinColumn(name = "acdc_year_id")
	private AcademicYearEntity academicYear;

	@ManyToOne
	@JoinColumn(name = "gender_id")
	private GenderEntity gender;

	@ManyToOne
	@JoinColumn(name = "adms_type_id")
	private AdmissionTypeEntity admissionType;

	@ManyToOne
	@JoinColumn(name = "cmps_id")
	private CampusEntity campus;

	@ManyToOne
	@JoinColumn(name = "stud_type_id")
	private StudentTypeEntity studentType;

	@ManyToOne
	@JoinColumn(name = "study_type_id")
	private StuStudyTypeEntity studyType;

	@ManyToOne
	@JoinColumn(name = "section_id")
	private SectionEntity section;

	@ManyToOne
	@JoinColumn(name = "quota_id")
	private QuotaEntity quota;

	@ManyToOne
	@JoinColumn(name = "status_id")
	private StatusEntity status;

	@ManyToOne
	@JoinColumn(name = "class_id")
	private StudentClassEntity studentClass;

	@ManyToOne
	@JoinColumn(name = "pro_id", referencedColumnName = "emp_id")
	private EmployeeEntity employee;

	@ManyToOne
	@JoinColumn(name = "pre_school_state_id", referencedColumnName = "state_id")
	private StateEntity state;

	@ManyToOne
	@JoinColumn(name = "pre_school_district_id", referencedColumnName = "district_id")
	private DistrictEntity district;

	@ManyToOne
	@JoinColumn(name = "school_type_id")
	private CampusSchoolTypeEntity campusSchoolType;

	@ManyToOne
	@JoinColumn(name = "stream_id")
	private StreamEntity stream;

	@ManyToOne
	@JoinColumn(name = "program_id")
	private ProgramNameEntity programName;

	@ManyToOne
	@JoinColumn(name = "exam_program_id")
	private ExamProgramEntity examProgram;

	@ManyToOne
	@JoinColumn(name = "cmps_orientation_id")
	private CmpsOrientationEntity cmpsOrientation;
	
	@ManyToOne
	@JoinColumn(name = "pre_school_type_id",referencedColumnName = "school_type_id")
	private CampusSchoolTypeEntity preCampusSchoolType;

}
