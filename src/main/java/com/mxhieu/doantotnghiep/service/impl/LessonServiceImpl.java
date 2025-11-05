package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.dto.request.LessonRequest;
import com.mxhieu.doantotnghiep.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {
    private final
    @Override
    public void createLesson(LessonRequest lessonRequest, MultipartFile mediaAcess, List<MultipartFile> materials) {

    }

    @Override
    public int getMaxOrder(Integer moduleId) {
        return 0;
    }
}
