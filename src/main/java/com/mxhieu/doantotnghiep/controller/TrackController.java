package com.mxhieu.doantotnghiep.controller;

import com.mxhieu.doantotnghiep.dto.response.ApiResponse;
import com.mxhieu.doantotnghiep.dto.response.TrackResponse;
import com.mxhieu.doantotnghiep.entity.TrackEntity;
import com.mxhieu.doantotnghiep.repository.TrackRepository;
import com.mxhieu.doantotnghiep.service.TrackService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tracks")
@RequiredArgsConstructor
public class TrackController {
    private  final TrackService trackService;
    private final TrackRepository trackRepository;
    @GetMapping
    public ApiResponse<Object> findAll() {
        return new ApiResponse<List<TrackResponse>>()
                .builder()
                .code(200)
                .message("Success")
                .data(trackService.findAll())
                .build();
    }
    @GetMapping("/track")
    public ApiResponse<Object> getTrack(@RequestParam String code) {
        System.out.println("Code received: " + code);
        return new ApiResponse<TrackEntity>()
                .builder()
                .code(200)
                .message("Success")
                .data(trackRepository.findByCode(code).orElseThrow(() -> new RuntimeException("Track not found")))
                .build();
    }
}
