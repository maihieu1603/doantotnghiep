package com.mxhieu.doantotnghiep.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "mediaquestion")
public class MediaQuestionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;

    @Column(name = "Skill")
    private String skill;

    @Column(name = "Type")
    private String type;

    @Column(name = "Section")
    private String section;

    @Column(name = "AudioUrl")
    private String audioUrl;

    @Column(name = "ImageUrl")
    private String imageUrl;

    @Column(name = "Scirpt")
    private String scirpt;
}
