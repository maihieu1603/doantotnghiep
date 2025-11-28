package com.mxhieu.doantotnghiep.repository;

import com.mxhieu.doantotnghiep.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<CourseEntity, Integer> {
    List<CourseEntity> findByTeacherprofile_Id(Integer teacherId);


}
