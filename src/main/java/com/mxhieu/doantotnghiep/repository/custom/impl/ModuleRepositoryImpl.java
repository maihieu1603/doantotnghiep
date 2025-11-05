package com.mxhieu.doantotnghiep.repository.custom.impl;

import com.mxhieu.doantotnghiep.repository.custom.ModuleRepositoryCustom;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@SuppressWarnings("JpaQueryApiInspection")
@Repository
public class ModuleRepositoryImpl implements ModuleRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Long getMaxOrder(Integer courseId) {
        String sql = "SELECT COALESCE(MAX(OrderIndex), 0) FROM module WHERE CourseId = :courseId";

        Object result = entityManager.createNativeQuery(sql)
                .setParameter("courseId", courseId)
                .getSingleResult();

        return ((Number) result).longValue();
    }
    @Transactional
    @Override
    public void flushOrderIndex(Integer courseId, Long orderIndex) {
        String sql = """
            UPDATE module
            SET OrderIndex = OrderIndex + 1
            WHERE CourseId = :courseId
            AND OrderIndex >= :orderIndex
        """;

        entityManager.createNativeQuery(sql)
                .setParameter("courseId", courseId)
                .setParameter("orderIndex", orderIndex)
                .executeUpdate();
    }
}
