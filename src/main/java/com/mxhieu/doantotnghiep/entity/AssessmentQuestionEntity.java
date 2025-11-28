package com.mxhieu.doantotnghiep.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "assessmentquestion")
public class AssessmentQuestionEntity {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "AssessmentID")
    private Integer assessmentId;

    @Column(name = "Section")
    private String section;

    @Column(name = "Stem")
    private String stem;

    @Column(name = "Type")
    private String type;

    @Column(name = "MetadataJson")
    private byte[] metadata;
}
