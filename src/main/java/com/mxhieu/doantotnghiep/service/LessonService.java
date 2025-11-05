package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.request.LessonRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface LessonService {
    void createLesson(LessonRequest lessonRequest, MultipartFile mediaAcess, List<MultipartFile> materials);
    int getMaxOrder(Integer moduleId);
}
