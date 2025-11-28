package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.converter.TrackConverter;
import com.mxhieu.doantotnghiep.dto.response.TrackResponse;
import com.mxhieu.doantotnghiep.entity.TrackEntity;
import com.mxhieu.doantotnghiep.exception.AppException;
import com.mxhieu.doantotnghiep.exception.ErrorCode;
import com.mxhieu.doantotnghiep.repository.TrackRepository;
import com.mxhieu.doantotnghiep.service.TrackService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrackServiceImpl implements TrackService {
    private final TrackRepository trackRepository;
    private final TrackConverter trackConverter;
    @Override
    public List<TrackResponse> findAll(String type) {
        List<TrackResponse> results = new ArrayList<>();
        trackRepository.findAll().forEach(track -> {
            results.add(trackConverter.toResponse(track, TrackResponse.class));
        });
        return results;
    }

    @Override
    public TrackResponse getCoursesByTrackCode(String code, String type) {
        return trackConverter.toTrackResponseWithCourses(trackRepository.findByCode(code).orElseThrow(()-> new AppException(ErrorCode.TRACK_NOT_FOUND)),type);
    }


    @Override
    public List<TrackResponse> findAllByTeacher(String type, Integer teacherId) {
        List<TrackEntity> trackEntities = trackRepository.findAll();
        List<TrackResponse> results = trackEntities.stream().map(trackEntity -> trackConverter.toTrackResponseWithCoursesByTeacher(trackEntity,type,teacherId)).toList();
        return results;
    }

    @Override
    public List<TrackResponse> findAllByAdmin(String type) {
        List<TrackEntity> trackEntities = trackRepository.findAll();
        List<TrackResponse> results = trackEntities.stream().map(trackEntity -> trackConverter.toTrackResponseWithCoursesByAmin(trackEntity,type)).toList();
        return results;
    }
}
