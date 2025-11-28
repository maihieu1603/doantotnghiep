package com.mxhieu.doantotnghiep.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mxhieu.doantotnghiep.dto.request.ExerciseAndQuestionRequest;
import com.mxhieu.doantotnghiep.dto.request.ExerciseRequest;
import com.mxhieu.doantotnghiep.dto.request.ExerciseTypeRequest;
import com.mxhieu.doantotnghiep.dto.response.ApiResponse;
import com.mxhieu.doantotnghiep.dto.response.ExerciseResponse;
import com.mxhieu.doantotnghiep.dto.response.ExerciseTypeResponse;
import com.mxhieu.doantotnghiep.repository.ExerciseRepository;
import com.mxhieu.doantotnghiep.service.ExerciseService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("exercises")
@RequiredArgsConstructor
public class ExerciseController {
    private  final ExerciseService exerciseService;
    @PostMapping()
    ApiResponse<?> createExercise(@RequestBody ExerciseRequest exerciseRequest){
        exerciseService.createExercise(exerciseRequest);
        ApiResponse<ExerciseResponse> response = ApiResponse.<ExerciseResponse>builder()
                .code(200)
                .message("Exercise Created")
                .build();
        return response;
    }
    @GetMapping("/orderIndext/{lessonId}")
    ApiResponse<?> getOrderIndex(@PathVariable Integer lessonId){
        return ApiResponse.builder()
                .code(200)
                .data(exerciseService.getMaxOrder(lessonId))
                .build();
    }

    @PostMapping(consumes = "multipart/form-data")
    ApiResponse<?> createExerciseAndQuestions(@RequestPart String exerciseRequest,
                                              @RequestPart(required = false) MultipartFile mediaFiles) {

        ObjectMapper mapper = new ObjectMapper();
        ExerciseAndQuestionRequest request = null;
        try {
            request = mapper.readValue(exerciseRequest, ExerciseAndQuestionRequest.class);
            request.setMediaData(mediaFiles.getBytes());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        exerciseService.createExerciseAndQuestion(request);
        return ApiResponse.builder()
                .code(200)
                .message("Success")
                .build();
    }
    @GetMapping("/lesson/{lessonId}")
    ApiResponse<?> getExerciseIdByLessonId(@PathVariable Integer lessonId) {
        return ApiResponse.builder()
                .code(200)
                .message("Success")
                .data(exerciseService.getExerciseIdByLessonId(lessonId))
                .build();
    }
    @GetMapping("/student")
    ApiResponse<?> getExerciseByIdForStudent(@RequestParam Integer id,
                                             @RequestParam Integer studentProfileId) {
        ExerciseResponse exerciseResponse = exerciseService.getExerciseDetailById(id, studentProfileId);
        return ApiResponse.builder()
                .code(200)
                .message("Success")
                .data(exerciseResponse)
                .build();
    }
    @GetMapping("/lesson/{lessonId}/summary")
    ApiResponse<?> getSummaryByLessonId(@PathVariable Integer lessonId) {
        return ApiResponse.builder()
            .code(200)
            .data(exerciseService.getSummaryExercisesByLessonId(lessonId))
            .build();
    }
}
