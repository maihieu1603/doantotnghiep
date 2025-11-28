package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.response.TrackResponse;

import java.util.List;

public interface TrackService {
    List<TrackResponse> findAll(String type);

    TrackResponse getCoursesByTrackCode(String code,String type);

    List<TrackResponse> findAllByTeacher(String type,Integer teacherId);

    List<TrackResponse> findAllByAdmin(String type);
}
