package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.converter.CourseConverter;
import com.mxhieu.doantotnghiep.converter.LessonConverter;
import com.mxhieu.doantotnghiep.converter.ModuleConverter;
import com.mxhieu.doantotnghiep.dto.request.CourseRequest;
import com.mxhieu.doantotnghiep.dto.request.ModuleRequest;
import com.mxhieu.doantotnghiep.dto.response.CourseResponse;
import com.mxhieu.doantotnghiep.dto.response.ModuleResponse;
import com.mxhieu.doantotnghiep.entity.CourseEntity;
import com.mxhieu.doantotnghiep.entity.ModuleEntity;
import com.mxhieu.doantotnghiep.exception.AppException;
import com.mxhieu.doantotnghiep.exception.ErrorCode;
import com.mxhieu.doantotnghiep.repository.CourseRepository;
import com.mxhieu.doantotnghiep.service.CourseService;
import com.mxhieu.doantotnghiep.service.LessonService;
import com.mxhieu.doantotnghiep.service.ModuleService;
import com.mxhieu.doantotnghiep.utils.LessonComparator;
import com.mxhieu.doantotnghiep.utils.ModuleComparator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final CourseConverter courseConverter;
    private final LessonService lessonService;
    private final ModuleService moduleService;
    private final LessonConverter lessonConverter;

    private final ModuleConverter moduleConverter;
    @Override
    public void addCourseToTrack(CourseRequest request, MultipartFile file) {
        CourseEntity course = courseConverter.toCourseEntity(request, file);
        courseRepository.save(course);
    }
    @Override
    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(courseConverter::toCourseResponse)
                .toList();
    }

    @Override
    public CourseResponse getCourseById(Integer id) {
        CourseResponse response = courseConverter.toCourseResponse(courseRepository.findById(id).orElseThrow(()-> new AppException(ErrorCode.COURSE_NOT_FOUND)));
        return response;
    }

    @Override
    public CourseResponse getListModulesDetail(Map<String, Object> request) {
        CourseRequest courseRequest = courseConverter.toRequest(request, CourseRequest.class);
        CourseEntity courseEntity = courseRepository.findById(courseRequest.getId()).orElseThrow(() -> new AppException(ErrorCode.COURSE_NOT_FOUND));
        CourseResponse response = courseConverter.toCourseResponse(courseEntity);
        response.setModules(moduleService.getResponseDetailList(courseEntity.getModules(), courseRequest.getStudentProfileId()));
        Collections.sort(response.getModules(), new ModuleComparator());
        response.getModules().stream().forEach(moduleResponse -> {
            Collections.sort(moduleResponse.getLessons(), new LessonComparator());
        });
        return response;
    }

    @Override
    public List<CourseResponse> getCoursesByTeacherId(Integer teacherId) {
        return courseRepository.findByTeacherprofile_Id(teacherId)
                .stream()
                .map(courseConverter::toCourseResponseByTeacher)
                .toList();
    }

    @Override
    public CourseResponse getCourseAndModuleByCourseIdByTeacher(Integer id) {
        CourseEntity courseEntity = courseRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.COURSE_NOT_FOUND));
        CourseResponse response = courseConverter.toCourseResponseByTeacher(courseEntity);
        List<ModuleResponse> moduleResponses = new ArrayList<>();
        for(ModuleEntity moduleRequest : courseEntity.getModules()){
            ModuleResponse moduleResponse = moduleConverter.toResponseByTeacherOrAdmin(moduleRequest);
            moduleResponse.setLessons(lessonConverter.toResponseByTeacherOrAdmin(moduleRequest.getLessons()));
            moduleResponses.add(moduleResponse);
        }
        Collections.sort(moduleResponses, new ModuleComparator());
        response.setModules(moduleResponses);
        return response;
    }
}
