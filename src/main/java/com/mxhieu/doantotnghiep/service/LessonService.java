package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.request.LessonRequest;
import com.mxhieu.doantotnghiep.dto.response.LessonResponse;
import com.mxhieu.doantotnghiep.entity.LessonEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface LessonService {
    void createLesson(LessonRequest lessonRequest, String videoPath, List<MultipartFile> materials);
    int getMaxOrder(Integer moduleId);
    List<LessonResponse> getLessons(Integer moduleId);
    int StarOfLesson(Integer lessonId, Integer userId);
    List<LessonResponse> getLessons(Integer moduleId, Integer studentProfileId);
    List<LessonResponse> getListLessonResponseDetail(List<LessonEntity> lessonEntities);

    LessonResponse getLesson(Integer id);
}
