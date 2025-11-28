package com.mxhieu.doantotnghiep.repository;

import com.mxhieu.doantotnghiep.entity.AttemptAnswerEntity;
import com.mxhieu.doantotnghiep.entity.AttemptEntity;
import com.mxhieu.doantotnghiep.repository.custom.AttemptAnswerRepositoryCustom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttemptAnswerRepository extends JpaRepository<AttemptAnswerEntity, Integer>, AttemptAnswerRepositoryCustom {
}
