package com.mxhieu.doantotnghiep.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "assessment")
public class AssessmentEntity {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "Version")
    private Integer version;

    @Column(name = "IsActive")
    private Integer isActive;

    @Column(name = "CreatedAt")
    private LocalDateTime createdAt;

    @Column(name = "tpye")
    private String tpye;

    @Column(name = "moduleID")
    private Integer moduleId;

    @OneToMany(mappedBy = "assessment", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AssessmentAttemptEntity> assessmentAttemptEntities;
}
