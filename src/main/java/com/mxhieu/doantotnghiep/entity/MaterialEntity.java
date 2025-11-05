package com.mxhieu.doantotnghiep.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "material")
public class MaterialEntity {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "Title")
    private String title;

    @Column(name = "Type")
    private String type;

    @Column(name = "Url")
    private String url;

    @Column(name = "MaterialData")
    private byte[] materialData;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LessonID")
    private LessonEntity lesson;
}
