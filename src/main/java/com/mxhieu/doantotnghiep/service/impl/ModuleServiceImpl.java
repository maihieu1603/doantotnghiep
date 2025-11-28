package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.converter.LessonConverter;
import com.mxhieu.doantotnghiep.converter.ModuleConverter;
import com.mxhieu.doantotnghiep.dto.request.ModuleRequest;
import com.mxhieu.doantotnghiep.dto.response.LessonResponse;
import com.mxhieu.doantotnghiep.dto.response.ModuleResponse;
import com.mxhieu.doantotnghiep.entity.ModuleEntity;
import com.mxhieu.doantotnghiep.exception.AppException;
import com.mxhieu.doantotnghiep.exception.ErrorCode;
import com.mxhieu.doantotnghiep.repository.LessonRepository;
import com.mxhieu.doantotnghiep.repository.ModuleRepository;
import com.mxhieu.doantotnghiep.service.LessonService;
import com.mxhieu.doantotnghiep.service.ModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ModuleServiceImpl implements ModuleService {
    private final ModuleRepository moduleRepository;
    private final ModuleConverter moduleConverter;
    private final LessonService lessonService;
    private final LessonRepository lessonRepository;
    private final LessonConverter lessonConverter;

    @Override
    public void addModule(ModuleRequest request) {
        ModuleEntity module = moduleConverter.toEntity(request,ModuleEntity.class);
        if(module.getOrderIndex() <= getMaxOrder(request.getCourseId())){
            moduleRepository.flushOrderIndex(request.getCourseId(), request.getOrderIndex());
        }
        moduleRepository.save(module);
    }

    @Override
    public List<ModuleResponse> getAll() {
        List<ModuleEntity> moduleEntities = moduleRepository.findAll();
        return moduleEntities.stream()
                .map(module -> moduleConverter.toResponse(module, ModuleResponse.class))
                .toList();
    }

    @Override
    public Long getMaxOrder(Integer courseId) {
        Long maxOrder = moduleRepository.getMaxOrder(courseId) + 1;
        return maxOrder;
    }
    @Override
    public Long compleatedStars(Integer courseId, Integer studentProfileId) {
        List<LessonResponse> lessonEntities = lessonService.getLessons(courseId);
        Long compleatedStar = 0L;
        for (LessonResponse lessonEntity : lessonEntities) {
            compleatedStar += lessonService.StarOfLesson(lessonEntity.getId(), studentProfileId);
        }
        return compleatedStar;
    }

    @Override
    public List<ModuleResponse> getResponseDetailList(List<ModuleEntity> moduleEntities, Integer studentProfileId) {
        List<ModuleResponse> moduleResponseList = new ArrayList<>();
        for(ModuleEntity moduleEntity : moduleEntities) {
            ModuleResponse moduleResponse = moduleConverter.toResponse(moduleEntity, ModuleResponse.class);
            moduleResponse.setTotalLessons(lessonRepository.countByModuleId(moduleEntity.getId()));
            moduleResponse.setCompletedLessons(moduleRepository.getCompletedLessonsOfStudent(moduleEntity.getId(), studentProfileId));
            moduleResponse.setTotalStar(moduleResponse.getTotalLessons() *  3);
            moduleResponse.setCompleteStar(compleatedStars(moduleEntity.getId(), studentProfileId));
            moduleResponse.setLessons(lessonService.getListLessonResponseDetail(moduleEntity.getLessons()));
            moduleResponseList.add(moduleResponse);
        }
        return moduleResponseList;
    }

    @Override
    public List<ModuleResponse> getAllModulesOfCourse(int courseId) {
        List<ModuleEntity> moduleEntities = moduleRepository.findByCourseIdOrderByOrderIndex(courseId);
        List<ModuleResponse> moduleResponseList = new ArrayList<>();
        for(ModuleEntity moduleEntity : moduleEntities) {
            ModuleResponse moduleResponse = moduleConverter.toResponseByTeacherOrAdmin(moduleEntity);
            moduleResponse.setLessons(lessonConverter.toResponseByTeacherOrAdmin(moduleEntity.getLessons()));
            moduleResponseList.add(moduleResponse);
        }
        return moduleResponseList;
    }

    @Transactional
    @Override
    public void updateModule(ModuleRequest request) {
        ModuleEntity moduleEntity = moduleRepository.findById(request.getId()).orElseThrow(() -> new AppException(ErrorCode.MODULE_NOT_FOUND));
        Long newIndext = request.getOrderIndex();
        Long oldIndext = moduleEntity.getOrderIndex();
        Integer courseId = moduleEntity.getCourse().getId();

        moduleRepository.decreaseOrderIndex(courseId, oldIndext);
        Long maxIndex = getMaxOrder(courseId);


        moduleEntity.setTitle(request.getTitle());
        if (newIndext < maxIndex) {
            moduleRepository.flushOrderIndex(courseId, request.getOrderIndex());
        }else{
            newIndext = maxIndex;
        }
        moduleEntity.setOrderIndex(newIndext);
        moduleRepository.save(moduleEntity);
    }

    @Override
    public void deleteModule(Integer id) {
        ModuleEntity moduleEntity = moduleRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.MODULE_NOT_FOUND));
        Long index = moduleEntity.getOrderIndex();
        Integer courseId = moduleEntity.getCourse().getId();

        moduleRepository.decreaseOrderIndex(courseId, index);

        moduleRepository.deleteById(id);
    }


}
