package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.request.CourseRequest;
import com.mxhieu.doantotnghiep.dto.response.CourseResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CourseService {
    void addCourseToTrack(CourseRequest request, MultipartFile file);
    public List<CourseResponse> getAllCourses();
}
