package com.mxhieu.doantotnghiep.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mxhieu.doantotnghiep.utils.ModuleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModuleResponse {
    private Integer id;
    private Integer courseId;
    private String title;
    private String description;
    private Long orderIndex;
    private Long Score;
    private Long totalLessons;
    private Long completedLessons;
    private Long totalStar;
    private Long completeStar;
    private ModuleType type;
    List<LessonResponse> lessons;
}
