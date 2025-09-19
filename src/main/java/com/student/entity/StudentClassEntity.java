package com.student.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "sce_class", schema = "sce_student")
public class StudentClassEntity {

    @Id
    @Column(name = "class_id")
    private int classId;

    @Column(name = "class_name")
    private String className;
}

