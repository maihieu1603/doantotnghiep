package com.mxhieu.doantotnghiep.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseResponse {
    private Integer id;
    private String title;
    private String description;
    private byte[] imgData;
    private String trackCode;
    private String trackName;
}
