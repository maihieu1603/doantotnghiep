package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.request.ExerciseAndQuestionRequest;
import com.mxhieu.doantotnghiep.dto.request.ExerciseRequest;
import com.mxhieu.doantotnghiep.dto.response.ExerciseResponse;

import java.util.List;

public interface ExerciseService {
    void createExerciseAndQuestion(ExerciseAndQuestionRequest request);
    void flushOrderIndex(Integer lessonId, Integer orderIndex);
    int getMaxOrder(Integer lessonId);

    List<Integer> getExerciseIdByLessonId(Integer lessonId);
    ExerciseResponse getExerciseDetailById(Integer exerciseId, Integer studentProfileId);

    List<ExerciseResponse> getSummaryExercisesByLessonId(Integer lessonId);

    void createExercise(ExerciseRequest exerciseRequest);
}
