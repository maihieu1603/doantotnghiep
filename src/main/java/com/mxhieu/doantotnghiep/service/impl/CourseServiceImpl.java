package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.converter.CourseConverter;
import com.mxhieu.doantotnghiep.dto.request.CourseRequest;
import com.mxhieu.doantotnghiep.dto.response.CourseResponse;
import com.mxhieu.doantotnghiep.entity.CourseEntity;
import com.mxhieu.doantotnghiep.repository.CourseRepository;
import com.mxhieu.doantotnghiep.repository.TrackRepository;
import com.mxhieu.doantotnghiep.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final TrackRepository trackRepository;
    private final CourseConverter courseConverter;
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

}
