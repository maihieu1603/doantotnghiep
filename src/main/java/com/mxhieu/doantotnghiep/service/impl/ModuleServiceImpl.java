package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.converter.ModuleConverter;
import com.mxhieu.doantotnghiep.dto.request.ModuleRequest;
import com.mxhieu.doantotnghiep.dto.response.ModuleResponse;
import com.mxhieu.doantotnghiep.entity.ModuleEntity;
import com.mxhieu.doantotnghiep.repository.ModuleRepository;
import com.mxhieu.doantotnghiep.service.ModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ModuleServiceImpl implements ModuleService {
    private final ModuleRepository moduleRepository;
    private final ModuleConverter moduleConverter;

    @Override
    public void addModule(ModuleRequest request) {
        ModuleEntity module = moduleConverter.toEntity(request,ModuleEntity.class);
        if(module.getOrderIndex() != getMaxOrder(request.getCourseId())){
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
}
