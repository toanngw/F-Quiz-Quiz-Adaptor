package com.example.quiz_adaptor.mapper;

import com.example.quiz_adaptor.util.enums.QuestionStatus;
import com.example.quiz_adaptor.util.enums.QuestionType;
import com.example.quiz_adaptor.domain.*;
import com.example.quiz_adaptor.entity.*;
import org.springframework.stereotype.Component;

@Component
public class QuestionMapper {

    public Question toDomain(QuestionEntity entity) {
        if (entity == null) return null;

        return Question.builder()
                .id(entity.getId())
                .uuid(entity.getUuid())
                .quizId(entity.getQuiz() != null ? entity.getQuiz().getId() : null)
                .content(entity.getContent())
                .type(QuestionType.valueOf(entity.getType()))
                .order(entity.getOrder())
                .points(entity.getPoints())
                .timeLimit(entity.getTimeLimit())
                .status(QuestionStatus.valueOf(entity.getStatus()))
                .createdBy(entity.getCreatedBy())
                .createdAt(entity.getCreatedAt())
                .modifiedAt(entity.getModifiedAt())
                .modifiedBy(entity.getModifiedBy())
                .deletedAt(entity.getDeletedAt())
                .deletedBy(entity.getDeletedBy())
                .build();
    }

    public QuestionEntity toEntity(Question domain, QuizEntity quiz) {
        if (domain == null) return null;

        QuestionEntity entity = QuestionEntity.builder()
                .id(domain.getId())
                .uuid(domain.getUuid())
                .quiz(quiz)
                .content(domain.getContent())
                .type(domain.getType().name())
                .order(domain.getOrder())
                .points(domain.getPoints())
                .timeLimit(domain.getTimeLimit())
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

    public void updateEntityFromDomain(Question domain, QuestionEntity entity) {
        entity.setContent(domain.getContent());
        entity.setType(domain.getType().name());
        entity.setOrder(domain.getOrder());
        entity.setPoints(domain.getPoints());
        entity.setTimeLimit(domain.getTimeLimit());
        entity.setStatus(domain.getStatus().name());
        entity.setModifiedBy(domain.getModifiedBy());
        entity.setModifiedAt(domain.getModifiedAt());
        entity.setDeletedBy(domain.getDeletedBy());
        entity.setDeletedAt(domain.getDeletedAt());
    }
}
