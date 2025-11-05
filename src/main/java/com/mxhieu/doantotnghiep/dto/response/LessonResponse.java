package com.mxhieu.doantotnghiep.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LessonResponse {
    private Integer id;
    private Integer moduleId;
    private String title;
    private String summary;
    private Integer durationMinutes;
    private Integer orderIndex;
    private Integer gatingRules;
}
