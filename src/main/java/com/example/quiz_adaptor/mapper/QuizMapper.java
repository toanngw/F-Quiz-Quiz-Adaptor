package com.example.quiz_adaptor.mapper;

import com.example.quiz_adaptor.domain.*;
import com.example.quiz_adaptor.entity.*;
import com.example.quiz_adaptor.util.enums.QuizDifficulty;
import com.example.quiz_adaptor.util.enums.QuizStatus;
import com.example.quiz_adaptor.util.enums.QuizType;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class QuizMapper {

    public Quiz toDomain(QuizEntity entity) {
        if (entity == null) return null;

        return Quiz.builder()
                .id(entity.getId())
                .uuid(entity.getUuid())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .duration(entity.getDuration())
                .difficulty(entity.getDifficulty() != null ? QuizDifficulty.valueOf(entity.getDifficulty()) : null)
                .quizType(QuizType.valueOf(entity.getQuizType()))
                .maxAttempts(entity.getMaxAttempts())
                .showCorrectAnswers(entity.getShowCorrectAnswers())
                .shuffleQuestions(entity.getShuffleQuestions())
                .shuffleOptions(entity.getShuffleOptions())
                .generateFact(entity.getGenerateFact())
                .status(QuizStatus.valueOf(entity.getStatus()))
                .createdBy(entity.getCreatedBy())
                .createdAt(entity.getCreatedAt())
                .modifiedAt(entity.getModifiedAt())
                .modifiedBy(entity.getModifiedBy())
                .deletedAt(entity.getDeletedAt())
                .deletedBy(entity.getDeletedBy())
                .build();
    }

    public QuizEntity toEntity(Quiz domain) {
        if (domain == null) return null;

        QuizEntity entity = QuizEntity.builder()
                .id(domain.getId())
                .uuid(domain.getUuid())
                .title(domain.getTitle())
                .description(domain.getDescription())
                .duration(domain.getDuration())
                .difficulty(domain.getDifficulty() != null ? domain.getDifficulty().name() : null)
                .quizType(domain.getQuizType().name())
                .maxAttempts(domain.getMaxAttempts())
                .showCorrectAnswers(domain.getShowCorrectAnswers())
                .shuffleQuestions(domain.getShuffleQuestions())
                .shuffleOptions(domain.getShuffleOptions())
                .generateFact(domain.getGenerateFact())
                .status(domain.getStatus().name())
                .build();

        entity.setCreatedBy(domain.getCreatedBy());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setModifiedAt(domain.getModifiedAt());
        entity.setModifiedBy(domain.getModifiedBy());
        entity.setDeletedAt(domain.getDeletedAt());
        entity.setDeletedBy(domain.getDeletedBy());

        return entity;
    }

    public void updateEntityFromDomain(Quiz domain, QuizEntity entity) {
        entity.setTitle(domain.getTitle());
        entity.setDescription(domain.getDescription());
        entity.setDuration(domain.getDuration());
        entity.setDifficulty(domain.getDifficulty() != null ? domain.getDifficulty().name() : null);
        entity.setQuizType(domain.getQuizType().name());
        entity.setMaxAttempts(domain.getMaxAttempts());
        entity.setShowCorrectAnswers(domain.getShowCorrectAnswers());
        entity.setShuffleQuestions(domain.getShuffleQuestions());
        entity.setShuffleOptions(domain.getShuffleOptions());
        entity.setGenerateFact(domain.getGenerateFact());
        entity.setStatus(domain.getStatus().name());
        entity.setModifiedBy(domain.getModifiedBy());
        entity.setModifiedAt(domain.getModifiedAt());
        entity.setDeletedBy(domain.getDeletedBy());
        entity.setDeletedAt(domain.getDeletedAt());
    }
}

