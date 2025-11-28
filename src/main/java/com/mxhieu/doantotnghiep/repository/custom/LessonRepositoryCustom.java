package com.mxhieu.doantotnghiep.repository.custom;

public interface LessonRepositoryCustom {
    int getMaxOrder(Integer moduleId);
    void flushOrderIndex(Integer moduleId, Integer orderIndex);
    int countStarOfLessonsByUserId(Integer userId, Integer LessonId);

    int totalScroreOfLesson(Integer lessonId, Integer userId);
}
