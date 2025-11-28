package com.mxhieu.doantotnghiep.converter;

import com.mxhieu.doantotnghiep.converter.base.BaseConverter;
import com.mxhieu.doantotnghiep.dto.request.LessonRequest;
import com.mxhieu.doantotnghiep.dto.response.LessonResponse;
import com.mxhieu.doantotnghiep.dto.response.MaterialResponse;
import com.mxhieu.doantotnghiep.dto.response.MediaAssetResponse;
import com.mxhieu.doantotnghiep.entity.LessonEntity;
import com.mxhieu.doantotnghiep.repository.LessonRepository;
import com.mxhieu.doantotnghiep.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
@Component
public class LessonConverter extends BaseConverter<LessonEntity, LessonRequest, LessonResponse> {
    @Autowired
    ModelMapper modelMapper;
    @Override
    public LessonResponse toResponse(LessonEntity entity, Class<LessonResponse> responseClass) {
        LessonResponse result = super.toResponse(entity, responseClass);

        result.setMaterials(
                entity.getMaterialEntities().stream()
                        .map(m -> MaterialResponse.builder()
                                .id(m.getId())
                                .title(m.getTitle())
                                .type(m.getType())
                                .url(m.getUrl())
                                .materialData(m.getMaterialData())
                                .build())
                        .toList()
        );

        result.setMediaassets(
                entity.getMediaassets().stream()
                        .map(a -> MediaAssetResponse.builder()
                                .id(a.getId())
                                .type(a.getType())
                                .url(a.getUrl())
                                .lengthSec(a.getLengthSec())
                                .transcriptUrl(a.getTranscriptUrl())
                                .mediaData(a.getMediaData())
                                .build())
                        .toList()
        );

        return result;
    }
    public List<LessonResponse> toListResponseNoMaterialMediaasset(List<LessonEntity> entities) {
        return entities.stream()
                .map(entity -> {
                    LessonResponse response = LessonResponse.builder()
                            .id(entity.getId())
                            .title(entity.getTitle())
                            .summary(entity.getSummary())
                            .durationMinutes(entity.getDurationMinutes())
                            .orderIndex(entity.getOrderIndex())
                            .gatingRules(entity.getGatingRules())
                            .build();
                    return response;
                })
                .toList();
    }

    public List<LessonResponse> toResponseByTeacherOrAdmin(List<LessonEntity> lessons) {
        List<LessonResponse> responses = new ArrayList<>();
        for (LessonEntity lesson : lessons) {
            LessonResponse response = LessonResponse.builder()
                    .id(lesson.getId())
                    .title(lesson.getTitle())
                    .orderIndex(lesson.getOrderIndex())
                    .build();
            responses.add(response);
        }
        Collections.sort(responses, (a, b) -> a.getOrderIndex().compareTo(b.getOrderIndex()));
        return responses;
    }
}
