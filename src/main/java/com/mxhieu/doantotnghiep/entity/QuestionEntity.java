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
@Table(name = "question")
public class QuestionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "QuestionText")
    private String questionText;

    @Column(name = "MediaQuestionID")
    private Integer mediaQuestionId;

    @Column(name = "ExamID")
    private Integer examId;

    @Column(name = "`Explain`")
    private String explain;

    @OneToMany(mappedBy = "question",fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    List<ChoiceEntity> choices;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ExerciseID")
    private ExerciseEntity exercise;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UserID")
    UserEntity user;

    @OneToMany(mappedBy = "question",fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    List<AttemptAnswerEntity> attemptAnswers;


}
