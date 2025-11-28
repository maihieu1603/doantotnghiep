package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.controller.MaterialConverter;
import com.mxhieu.doantotnghiep.controller.MediaAssetConverter;
import com.mxhieu.doantotnghiep.converter.LessonConverter;
import com.mxhieu.doantotnghiep.dto.request.LessonRequest;
import com.mxhieu.doantotnghiep.dto.response.LessonResponse;
import com.mxhieu.doantotnghiep.entity.LessonEntity;
import com.mxhieu.doantotnghiep.entity.MaterialEntity;
import com.mxhieu.doantotnghiep.entity.MediaAssetEntity;
import com.mxhieu.doantotnghiep.exception.AppException;
import com.mxhieu.doantotnghiep.exception.ErrorCode;
import com.mxhieu.doantotnghiep.repository.*;
import com.mxhieu.doantotnghiep.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {
    private final LessonRepository lessonRepository;
    private final LessonConverter lessonConverter;
    private final ExerciseRepository exerciseRepository;

    private final MediaAssetRepository mediaAssetRepository;
    private final MaterialConverter materialConverter;
    private final MaterialRepository materialRepository;
    private final MediaAssetConverter mediaAssetConverter;
    private final ModuleRepository moduleRepository;

    @Transactional
    @Override
    public void createLesson(LessonRequest lessonRequest, String videoPath, List<MultipartFile> materials) {

        // convert nội dung lesson
        LessonEntity lessonEntity = lessonConverter.toEntity(lessonRequest, LessonEntity.class);

        // Tạo MediaAssetEntity nhưng KHÔNG lưu byte[] video
        MediaAssetEntity mediaassetEntity = new MediaAssetEntity();
        mediaassetEntity.setName(videoPath.substring(videoPath.lastIndexOf("/") + 1)); // lấy tên file
        mediaassetEntity.setUrl(videoPath); // đường dẫn file đã merge
        mediaassetEntity.setType("video/mp4");   // hoặc lấy từ FE
        mediaassetEntity.setLesson(lessonEntity);

        // convert materials (vẫn giữ)
        List<MaterialEntity> materialEntities = materialConverter.toListMaterialEntity(materials, lessonEntity);

        // gán module
        lessonEntity.setDurationMinutes(80);
        lessonEntity.setModule(
                moduleRepository.findById(lessonRequest.getModuleId()).orElseThrow()
        );

        // Cập nhật orderIndex
        lessonRepository.flushOrderIndex(lessonRequest.getModuleId(), lessonRequest.getOrderIndex());

        // Lưu dữ liệu
        lessonRepository.save(lessonEntity);
        materialRepository.saveAll(materialEntities);
        mediaAssetRepository.save(mediaassetEntity);
    }
    @Override
    public int getMaxOrder(Integer moduleId) {
        return lessonRepository.getMaxOrder(moduleId) + 1;
    }

    @Override
    public List<LessonResponse> getLessons(Integer moduleId) {
        List<LessonEntity> lessonEntities = lessonRepository.findByModuleId(moduleId);
        return lessonConverter.toResponseList(lessonEntities, LessonResponse.class);
    }

    @Override
    public List<LessonResponse> getLessons(Integer moduleId, Integer studentProfileId) {
        List<LessonEntity> lessonEntities = lessonRepository.findByModuleId(moduleId);
        return lessonEntities.stream()
                .map(entity -> {
                    LessonResponse response = lessonConverter.toResponse(entity, LessonResponse.class);
                    response.setStar(StarOfLesson(entity.getId(), studentProfileId));
                    return response;
                })
                .toList();
    }

    @Override
    public List<LessonResponse> getListLessonResponseDetail(List<LessonEntity> lessonEntities) {
        return lessonConverter.toListResponseNoMaterialMediaasset(lessonEntities);
    }

    @Override
    public LessonResponse getLesson(Integer id) {
        LessonEntity lessonEntity = lessonRepository.findById(id).orElseThrow(()-> new AppException(ErrorCode.LESSON_NOT_FOUND));
        return lessonConverter.toResponse(lessonEntity, LessonResponse.class);
    }

    @Override
    public int StarOfLesson(Integer lessonId, Integer userId) {
        int tongDiemDatDuoc = lessonRepository.totalScroreOfLesson(lessonId, userId);
        Long diemToiDa = exerciseRepository.countByLessonId(lessonId) * 100;
        float phanTramDiem = (float) tongDiemDatDuoc / diemToiDa * 100;
        if(phanTramDiem == 0 || tongDiemDatDuoc == 0) {
            return 0;
        } else if(phanTramDiem < 50) {
            return 1;
        } else if (phanTramDiem >= 50 && phanTramDiem < 80) {
            return 2;
        } else {
            return 3;
        }
    }
}
