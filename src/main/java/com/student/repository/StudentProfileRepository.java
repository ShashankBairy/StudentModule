package com.student.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.student.entity.StudentProfileView;

@Repository
public interface StudentProfileRepository extends JpaRepository<StudentProfileView, String> {

	@Query("Select s from StudentProfileView s where s.studentAdmissionNo =:stud_adms_no")
	public Optional<StudentProfileView> studentProfileDetails(@Param("studentAdmissionNo") 
	String studentAdmissionNo);

}
