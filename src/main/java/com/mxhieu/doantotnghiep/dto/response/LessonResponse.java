package com.mxhieu.doantotnghiep.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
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
public class LessonResponse {
    private Integer id;
    private Integer moduleId;
    private String title;
    private String summary;
    private Integer durationMinutes;
    private Integer orderIndex;
    private Integer gatingRules;
    private List<MediaAssetResponse> mediaassets;
    private List<MaterialResponse> materials;
    private Integer star;
    private Float completionRate;

}
