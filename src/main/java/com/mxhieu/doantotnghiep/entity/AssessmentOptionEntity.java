package com.mxhieu.doantotnghiep.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "assessmentoption")
public class AssessmentOptionEntity {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "AssessmentQuestionID")
    private Integer assessmentQuestionId;

    @Column(name = "Content")
    private String content;

    @Column(name = "IsCorrect")
    private Boolean isCorrect;

    @OneToMany(mappedBy = "assessmentOption", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    List<AssessmentAnswerEntity> assessmentAnswers;
}
