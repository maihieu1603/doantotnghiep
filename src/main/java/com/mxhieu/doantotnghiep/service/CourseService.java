package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.request.CourseRequest;
import com.mxhieu.doantotnghiep.dto.response.CourseResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface CourseService {
    void addCourseToTrack(CourseRequest request, MultipartFile file);
    public List<CourseResponse> getAllCourses();

    CourseResponse getCourseById(Integer id);

    CourseResponse getListModulesDetail(Map<String, Object> moduleRequest);


    public List<CourseResponse> getCoursesByTeacherId(Integer teacherId);

    CourseResponse getCourseAndModuleByCourseIdByTeacher(Integer id);
}
