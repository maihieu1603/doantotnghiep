package com.mxhieu.doantotnghiep.controller;


import com.mxhieu.doantotnghiep.dto.request.TeacherprofileRequest;
import com.mxhieu.doantotnghiep.dto.response.ApiResponse;
import com.mxhieu.doantotnghiep.dto.response.TeacherprofileResponse;
import com.mxhieu.doantotnghiep.service.TeacherprofileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/teacherprofiles")
@RequiredArgsConstructor
public class TeacherprofileController {

    private final TeacherprofileService teacherprofileService;
    @PostMapping("/checkEmail")
    public ApiResponse checkEmail(@RequestBody String email) {
        teacherprofileService.checkEmailExists(email);
        return ApiResponse.builder()
                .code(200)
                .message("success")
                .build();
    }

    @PostMapping("/create")
    public ApiResponse createTeacherProfile(@RequestBody TeacherprofileRequest request) {
        teacherprofileService.createTeacherProfile(request);
        return ApiResponse.builder()
                .code(200)
                .message("success")
                .build();
    }
    @GetMapping()
    public ApiResponse<List<TeacherprofileResponse>> getAllTeacherProfiles() {
        return ApiResponse.<List<TeacherprofileResponse>>builder()
                .code(200)
                .message("success")
                .data(teacherprofileService.getAllTeacherProfiles())
                .build();
    }
    @GetMapping("/Teacherprofile")
    public ApiResponse<TeacherprofileResponse> getTeacherprofile(@RequestParam Integer id) {

        return ApiResponse.<TeacherprofileResponse>builder()
                .code(200)
                .message("Success")
                .data(teacherprofileService.getTeacherProfileByID(id))
                .build();
    }
}
