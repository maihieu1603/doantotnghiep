package com.mxhieu.doantotnghiep.converter;

import com.mxhieu.doantotnghiep.dto.response.TeacherprofileResponse;
import com.mxhieu.doantotnghiep.entity.TeacherprofileEntity;
import org.checkerframework.checker.units.qual.A;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TeacherprofileConverter {
    @Autowired
    ModelMapper modelMapper;
    public TeacherprofileResponse convertToTeacherprofileResponse(TeacherprofileEntity teacherprofileEntity) {
        TeacherprofileResponse teacherprofileResponse = modelMapper.map(teacherprofileEntity, TeacherprofileResponse.class);
        return  teacherprofileResponse;
    }
}
