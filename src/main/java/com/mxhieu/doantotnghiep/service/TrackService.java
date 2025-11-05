package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.response.TrackResponse;

import java.util.List;

public interface TrackService {
    List<TrackResponse> findAll();
}
