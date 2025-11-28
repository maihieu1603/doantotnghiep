package com.mxhieu.doantotnghiep.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mxhieu.doantotnghiep.dto.request.LessonRequest;
import com.mxhieu.doantotnghiep.dto.response.ApiResponse;
import com.mxhieu.doantotnghiep.dto.response.LessonResponse;
import com.mxhieu.doantotnghiep.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/lessons")
@RequiredArgsConstructor
public class LessonController {
    private final LessonService lessonService;
    @PostMapping(consumes = "multipart/form-data")
    public ApiResponse<?> createLesson(
            @RequestPart("lesson") String lessonJson,
            @RequestPart("videoPath") String videoPath,
            @RequestPart("materials") List<MultipartFile> materials
    ) throws JsonProcessingException {

        ObjectMapper objectMapper = new ObjectMapper();
        LessonRequest lessonRequest = objectMapper.readValue(lessonJson, LessonRequest.class);

        lessonService.createLesson(lessonRequest, videoPath, materials);

        return ApiResponse.builder()
                .code(200)
                .message("create lesson success")
                .build();
    }
    @GetMapping("/max-order/{moduleId}")
    public ApiResponse<?> getMaxOrder(@PathVariable Integer moduleId) {
        Integer maxOrder = lessonService.getMaxOrder(moduleId);
        return new ApiResponse<Integer>().builder()
                .code(200)
                .message("Get max order success")
                .data(maxOrder)
                .build();
    }
    @GetMapping()
    public ApiResponse<?> getLessons(@RequestParam Integer moduleId) {
        List<LessonResponse> lessonResponses = lessonService.getLessons(moduleId);
        return new ApiResponse<List<LessonResponse>>().builder()
                .code(200)
                .message("Get lessons success")
                .data(lessonResponses)
                .build();
    }
    @GetMapping("{id}")
    public ApiResponse<?> getLesson(@PathVariable Integer id) {
        LessonResponse result = lessonService.getLesson(id);
        return new ApiResponse<List<LessonResponse>>().builder()
                .code(200)
                .message("Get lesson success")
                .data(result)
                .build();
    }
}
