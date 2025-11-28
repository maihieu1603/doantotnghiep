package com.mxhieu.doantotnghiep.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionRequest {
    private Integer id;
    private String question;
    private Integer userId;
    private Integer exerciseId;
    private Integer mediaQuestionId;
    private Integer examId;
    private String explain;
    private List<String> options;
    private Object answer;
}
