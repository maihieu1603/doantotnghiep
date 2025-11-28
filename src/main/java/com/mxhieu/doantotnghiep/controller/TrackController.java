package com.mxhieu.doantotnghiep.controller;

import com.mxhieu.doantotnghiep.dto.response.ApiResponse;
import com.mxhieu.doantotnghiep.dto.response.TrackResponse;
import com.mxhieu.doantotnghiep.entity.TrackEntity;
import com.mxhieu.doantotnghiep.repository.TrackRepository;
import com.mxhieu.doantotnghiep.service.TrackService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tracks")
@RequiredArgsConstructor
public class TrackController {
    private  final TrackService trackService;
    @GetMapping()
    public ApiResponse<Object> findAll() {
        return ApiResponse
                .builder()
                .code(200)
                .message("Success")
                .data(trackService.findAll("MAIN"))
                .build();
    }
    @GetMapping("/courses")
    public ApiResponse<Object> getCoursesOfTrackByAdmin(@RequestParam String type) {
        return ApiResponse
                .builder()
                .code(200)
                .message("Success")
                .data(trackService.findAllByAdmin(type))
                .build();
    }
    @GetMapping("/courses/teacher")
    public ApiResponse<Object> getCoursesOfTrackByTeacher(@RequestParam String type, @RequestParam Integer teacherId) {
        return ApiResponse
                .builder()
                .code(200)
                .message("Success")
                .data(trackService.findAllByTeacher(type,teacherId))
                .build();
    }
    @GetMapping("{code}/courses-main")
    public ApiResponse<Object> getCoursesMainByTrackId(@PathVariable String code) {
        return ApiResponse
                .builder()
                .code(200)
                .message("Success")
                .data(trackService.getCoursesByTrackCode(code,"Main"))
                .build();
    }
    @GetMapping("{code}/courses-support")
    public ApiResponse<Object> getCoursesSupportByTrackId(@PathVariable String code) {
        return ApiResponse
                .builder()
                .code(200)
                .message("Success")
                .data(trackService.getCoursesByTrackCode(code,"Support"))
                .build();
    }
}
