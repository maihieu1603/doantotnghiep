package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.request.TeacherprofileRequest;
import com.mxhieu.doantotnghiep.dto.response.TeacherprofileResponse;

import java.util.List;

public interface TeacherprofileService {
    void checkEmailExists(String email);
    void createTeacherProfile(TeacherprofileRequest request);

    List<TeacherprofileResponse> getAllTeacherProfiles();

    TeacherprofileResponse getTeacherProfileByID(Integer id);
}
