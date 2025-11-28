package com.mxhieu.doantotnghiep.service.impl;

import com.mxhieu.doantotnghiep.converter.ExerciseConverter;
import com.mxhieu.doantotnghiep.dto.request.ExerciseAndQuestionRequest;
import com.mxhieu.doantotnghiep.dto.request.ExerciseRequest;
import com.mxhieu.doantotnghiep.dto.request.QuestionRequest;
import com.mxhieu.doantotnghiep.dto.response.ChoiceResponse;
import com.mxhieu.doantotnghiep.dto.response.ExerciseResponse;
import com.mxhieu.doantotnghiep.dto.response.QuestionResponse;
import com.mxhieu.doantotnghiep.entity.*;
import com.mxhieu.doantotnghiep.exception.AppException;
import com.mxhieu.doantotnghiep.exception.ErrorCode;
import com.mxhieu.doantotnghiep.repository.*;
import com.mxhieu.doantotnghiep.service.ExerciseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciseServiceImpl implements ExerciseService {
    private  final ExerciseRepository exerciseRepository;
    private  final ExerciseTypeRepository exerciseTypeRepository;
    private  final LessonRepository lessonRepository;
    private final ExerciseConverter exerciseConverter;
    private final AttemptAnswerRepository attemptAnswerRepository;
    @Transactional
    @Override
    public void createExerciseAndQuestion(ExerciseAndQuestionRequest request) {
        flushOrderIndex(request.getLessonID(), request.getOrderIndex());
        ExerciseEntity exerciseEntity = ExerciseEntity.builder()
                .exercisetype(exerciseTypeRepository.findByCode(request.getType()).orElseThrow(()-> new AppException(ErrorCode.EXERCISE_TYPE_NOT_FOUND)))
                .lesson(lessonRepository.findById(request.getLessonID()).orElseThrow(()-> new AppException(ErrorCode.LESSON_NOT_FOUND)))
                .title(request.getTitle())
                .mediaData(request.getMediaData())
                .orderIndex(request.getOrderIndex())
                .build();

        List<QuestionEntity> questionEntities = new ArrayList<>();
        for(QuestionRequest requestQuestion : request.getQuestions()) {
            QuestionEntity questionEntity = QuestionEntity.builder()
                    .exercise(exerciseEntity)
                    .questionText(requestQuestion.getQuestion())
                    .explain(requestQuestion.getExplain())
                    .build();
            questionEntities.add(questionEntity);
            List<ChoiceEntity> choiceEntities;
            switch (request.getType()) {
                case "TRUE_FALSE": {
                    List<String> options = List.of("True", "False");
                    choiceEntities = createChoices(questionEntity, options,requestQuestion.getAnswer());
                    break;
                }
                case "MULTIPLE_CHOICE":
                case "SINGLE_CHOICE":
                case "INTERACTIVE": {
                    choiceEntities = createChoices(questionEntity, requestQuestion.getOptions(), requestQuestion.getAnswer());
                    break;
                }
                case "FILL_IN_THE_BLANK":{
                    choiceEntities = createChoices(questionEntity, null, requestQuestion.getAnswer());
                    break;
                }
                default:
                    choiceEntities = new ArrayList<>();
            }
            questionEntity.setChoices(choiceEntities);
        }
        exerciseEntity.setQuestions(questionEntities);
        exerciseRepository.save(exerciseEntity);
    }

    private List<ChoiceEntity> createChoices(QuestionEntity questionEntity, List<String> content, Object answer) {
        List<ChoiceEntity> choiceEntities = new ArrayList<>();
        if(content != null) {
            for(String option : content) {
                ChoiceEntity choiceEntity = ChoiceEntity.builder()
                        .question(questionEntity)
                        .content(option)
                        .build();
                if(answer instanceof List){
                    choiceEntity.setIsCorrect(((List<?>) answer).contains(option));
                }else{
                    choiceEntity.setIsCorrect(((String) answer).equals(option));
                }
                choiceEntities.add(choiceEntity);
            }
        }else{
            for(String option : (List<String>)answer) {
                ChoiceEntity choiceEntity = ChoiceEntity.builder()
                        .question(questionEntity)
                        .content(option)
                        .isCorrect(true)
                        .build();
                choiceEntities.add(choiceEntity);
            }
        }
        return choiceEntities;
    }

    @Override
    public void flushOrderIndex(Integer lessonId, Integer orderIndex) {
        exerciseRepository.flushOrderIndex(lessonId, orderIndex);
    }

    @Override
    public int getMaxOrder(Integer lessonId) {
        return exerciseRepository.getMaxOrder(lessonId) + 1;
    }

    @Override
    public List<Integer> getExerciseIdByLessonId(Integer lessonId) {
        return exerciseRepository.findAllExerciseIdsByLessonId(lessonId);
    }

    @Override
    public ExerciseResponse getExerciseDetailById(Integer exerciseId, Integer studentProfileId) {
        ExerciseEntity exerciseEntity = exerciseRepository.findById(exerciseId).orElseThrow(()-> new AppException(ErrorCode.EXERCISE_NOT_FOUND));
        boolean isCompleted = exerciseRepository.isExerciseCompletedByStudent(exerciseId, studentProfileId);
        ExerciseResponse response = exerciseConverter.toResponse(exerciseEntity, ExerciseResponse.class);
        response.setIsCompleted(isCompleted);
        if(isCompleted){
            List<QuestionResponse> questionResponses = response.getQuestions();
            for(QuestionResponse questionResponse : questionResponses){
                AttemptAnswerEntity attemptAnswerEntity = attemptAnswerRepository.findChoiced(questionResponse.getId(), studentProfileId);
                for (ChoiceResponse choiceResponse : questionResponse.getChoices()) {
                    if(attemptAnswerEntity.getChoice().getId().equals(choiceResponse.getId())){
                        choiceResponse.setSelected(true);
                        choiceResponse.setIsCorrect(attemptAnswerEntity.getIsCorrect());
                    }else{
                        choiceResponse.setSelected(false);
                    }
                }
            }
        }
        return response;
    }

    @Override
    public List<ExerciseResponse> getSummaryExercisesByLessonId(Integer lessonId) {
        List<ExerciseEntity> entities = exerciseRepository.findByLessonId(lessonId);
        List<ExerciseResponse> exerciseResponses = exerciseConverter.toResponseSummaryList(entities);
        return exerciseResponses;
     }

    @Override
    public void createExercise(ExerciseRequest exerciseRequest) {
        LessonEntity lessonEntity = lessonRepository.findById(exerciseRequest.getLessonID()).orElseThrow(()-> new AppException(ErrorCode.LESSON_NOT_FOUND));
        ExerciseTypeEntity exerciseTypeEntity = exerciseTypeRepository.findByCode(exerciseRequest.getType()).orElseThrow(()-> new AppException(ErrorCode.EXERCISE_TYPE_NOT_FOUND));
        ExerciseEntity exerciseEntity = exerciseConverter.toEntity(exerciseRequest, ExerciseEntity.class);
        exerciseEntity.setOrderIndex(getMaxOrder(exerciseRequest.getLessonID()));
        exerciseEntity.setLesson(lessonEntity);
        exerciseEntity.setExercisetype(exerciseTypeEntity);
        exerciseRepository.save(exerciseEntity);
    }
}
