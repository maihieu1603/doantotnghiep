package com.mxhieu.doantotnghiep.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "exercisetype")
public class ExerciseTypeEntity {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "Code")
    private String code;

    @Column(name = "Description")
    private String description;

    @OneToMany(mappedBy = "exercisetype", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private java.util.List<ExerciseEntity> exercises;

}
