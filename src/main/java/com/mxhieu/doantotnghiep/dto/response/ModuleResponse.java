package com.mxhieu.doantotnghiep.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ModuleResponse {
    private Integer id;
    private Integer courseId;
    private String title;
    private String description;
    private Long orderIndex;
    private int Score;
}
