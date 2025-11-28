package com.mxhieu.doantotnghiep.repository.custom.impl;

import com.mxhieu.doantotnghiep.repository.custom.LessonRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

public class LessonRepositoryImpl implements LessonRepositoryCustom {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public int getMaxOrder(Integer moduleId) {
        StringBuilder sql = new StringBuilder("SELECT COALESCE(MAX(OrderIndex), 0) FROM lesson WHERE ModuleId = :moduleId");
        Object result = entityManager.createNativeQuery(sql.toString())
                .setParameter("moduleId", moduleId)
                .getSingleResult();
        return ((Number) result).intValue();
    }

    @Transactional
    @Override
    public void flushOrderIndex(Integer moduleId, Integer orderIndex) {
        StringBuilder sql = new StringBuilder();
        sql.append("UPDATE lesson ")
           .append("SET OrderIndex = OrderIndex + 1 ")
           .append("WHERE ModuleId = :moduleId ")
           .append("AND OrderIndex >= :orderIndex");
        entityManager.createNativeQuery(sql.toString())
                .setParameter("moduleId", moduleId)
                .setParameter("orderIndex", orderIndex)
                .executeUpdate();
    }

    @Override
    public int countStarOfLessonsByUserId(Integer userId, Integer LessonId) {
        return 0;
    }

    @Override
    public int totalScroreOfLesson(Integer lessonId, Integer userId) {
        String sql = """
        SELECT SUM(a.ScorePercent)
        FROM lesson l
        JOIN exercise e ON l.id = e.lessonid
        JOIN attempt a ON e.id = a.exerciseid
        WHERE l.id = :lessonId AND a.studentprofileID = :userId
    """;

        Object result = entityManager.createNativeQuery(sql)
                .setParameter("lessonId", lessonId)
                .setParameter("userId", userId)
                .getSingleResult();

        return result != null ? ((Number) result).intValue() : 0;
    }


}
