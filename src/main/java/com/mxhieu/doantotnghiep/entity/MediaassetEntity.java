package com.mxhieu.doantotnghiep.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "mediaasset")
public class MediaassetEntity {
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "Type")
    private String type;

    @Column(name = "Url")
    private String url;

    @Column(name = "LengthSec")
    private Integer lengthSec;

    @Column(name = "TranscriptUrl")
    private String transcriptUrl;

    @Column(name = "MediaData")
    private byte[] mediaData;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LessonID")
    private LessonEntity lesson;
}
