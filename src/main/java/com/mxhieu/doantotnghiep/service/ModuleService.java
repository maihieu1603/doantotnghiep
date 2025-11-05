package com.mxhieu.doantotnghiep.service;

import com.mxhieu.doantotnghiep.dto.request.ModuleRequest;
import com.mxhieu.doantotnghiep.dto.response.ModuleResponse;

import java.util.List;

public interface ModuleService {
    void addModule(ModuleRequest request);
    List<ModuleResponse> getAll();

    Long getMaxOrder(Integer courseId);
}
