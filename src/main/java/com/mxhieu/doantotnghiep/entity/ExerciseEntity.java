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
@Table(name = "exercise")
public class ExerciseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;


    @Column(name = "Type")
    private String type;

    @Column(name = "Title")
    private String title;

    @Column(name = "Instruction")
    private String instruction;

    @Column(name = "OrderIndex")
    private int orderIndex;

    @Column(name = "UserID")
    private Integer userId;

    @Column(name = "MediaData")
    private byte[] mediaData;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ExerciseTypeID")
    private ExerciseTypeEntity exercisetype;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LessonID")
    private LessonEntity lesson;

    @OneToMany(mappedBy = "exercise", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    List<QuestionEntity> questions;

    @OneToMany(mappedBy = "exercise", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    List<AttemptEntity> attempts;


}
