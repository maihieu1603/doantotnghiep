package com.mxhieu.doantotnghiep.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mxhieu.doantotnghiep.dto.request.LessonRequest;
import com.mxhieu.doantotnghiep.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/lessons")
@RequiredArgsConstructor
public class LessonController {
    private final LessonService lessonService;
    @PostMapping("multipart/form-data")
    public String createLesson(@RequestPart("lesson") String lessonJson,
                               @RequestPart("mediaAcess") MultipartFile mediaAcess,
                               @RequestPart("materials") List<MultipartFile> materials) {
        ObjectMapper objectMapper = new ObjectMapper();
        try{
            LessonRequest lessonRequest = objectMapper.readValue(lessonJson, LessonRequest.class);
            lessonService.createLesson(lessonRequest, mediaAcess, materials);

        }catch (Exception e){

        }
    }
}
