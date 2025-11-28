package com.mxhieu.doantotnghiep.repository.custom.impl;

import com.mxhieu.doantotnghiep.entity.AttemptAnswerEntity;
import com.mxhieu.doantotnghiep.entity.AttemptEntity;
import com.mxhieu.doantotnghiep.repository.custom.AttemptAnswerRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class AttemptAnswerRepositoryImpl implements AttemptAnswerRepositoryCustom {
    @PersistenceContext
    EntityManager em;

    @Override
    public AttemptAnswerEntity findChoiced(Integer id, Integer studentProfileId) {
//        String sql = """
//        SELECT aa.*
//        FROM attemptAnswer aa
//        JOIN attempt a ON a.id = aa.attempt_id
//        WHERE aa.questionId = :id
//          AND a.studentProfileId = :studentProfileId
//        """;
//
//        return em.createNativeQuery(sql, AttemptEntity.class)
//                .setParameter("id", id)
//                .setParameter("studentProfileId", studentProfileId)
//                .getSingleResult();
        return new AttemptAnswerEntity();
    }

}
