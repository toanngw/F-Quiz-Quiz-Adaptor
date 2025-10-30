package com.example.quiz_adaptor.mapper;

import com.example.quiz_adaptor.domain.*;
import com.example.quiz_adaptor.entity.*;
import com.example.quiz_adaptor.util.enums.AttemptStatus;
import org.springframework.stereotype.Component;

@Component
public class QuizAttemptMapper {

    public QuizAttempt toDomain(QuizAttemptEntity entity) {
        if (entity == null) return null;

        return QuizAttempt.builder()
                .id(entity.getId())
                .uuid(entity.getUuid())
                .quizId(entity.getQuiz() != null ? entity.getQuiz().getId() : null)
                .nickname(entity.getNickname())
                .status(AttemptStatus.valueOf(entity.getStatus()))
                .score(entity.getScore())
                .correctAnswers(entity.getCorrectAnswers())
                .totalQuestions(entity.getTotalQuestions())
                .timeSpent(entity.getTimeSpent())
                .generatedFact(entity.getGeneratedFact())
                .startedAt(entity.getStartedAt())
                .completedAt(entity.getCompletedAt())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    public QuizAttemptEntity toEntity(QuizAttempt domain, QuizEntity quiz) {
        if (domain == null) return null;

        return QuizAttemptEntity.builder()
                .id(domain.getId())
                .uuid(domain.getUuid())
                .quiz(quiz)
                .nickname(domain.getNickname())
                .status(domain.getStatus().name())
                .score(domain.getScore())
                .correctAnswers(domain.getCorrectAnswers())
                .totalQuestions(domain.getTotalQuestions())
                .timeSpent(domain.getTimeSpent())
                .generatedFact(domain.getGeneratedFact())
                .startedAt(domain.getStartedAt())
                .completedAt(domain.getCompletedAt())
                .createdAt(domain.getCreatedAt())
                .build();
    }

    public void updateEntityFromDomain(QuizAttempt domain, QuizAttemptEntity entity) {
        entity.setNickname(domain.getNickname());
        entity.setStatus(domain.getStatus().name());
        entity.setScore(domain.getScore());
        entity.setCorrectAnswers(domain.getCorrectAnswers());
        entity.setTotalQuestions(domain.getTotalQuestions());
        entity.setTimeSpent(domain.getTimeSpent());
        entity.setGeneratedFact(domain.getGeneratedFact());
        entity.setStartedAt(domain.getStartedAt());
        entity.setCompletedAt(domain.getCompletedAt());
    }
}
