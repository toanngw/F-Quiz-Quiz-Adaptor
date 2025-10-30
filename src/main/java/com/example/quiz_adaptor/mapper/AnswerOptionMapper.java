package com.example.quiz_adaptor.mapper;

import com.example.quiz_adaptor.util.enums.AnswerOptionStatus;
import com.example.quiz_adaptor.domain.*;
import com.example.quiz_adaptor.entity.*;
import org.springframework.stereotype.Component;

@Component
public class AnswerOptionMapper {

    public AnswerOption toDomain(AnswerOptionEntity entity) {
        if (entity == null) return null;

        return AnswerOption.builder()
                .id(entity.getId())
                .uuid(entity.getUuid())
                .questionId(entity.getQuestion() != null ? entity.getQuestion().getId() : null)
                .content(entity.getContent())
                .isCorrect(entity.getIsCorrect())
                .order(entity.getOrder())
                .status(AnswerOptionStatus.valueOf(entity.getStatus()))
                .createdBy(entity.getCreatedBy())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getModifiedAt())
                .updatedBy(entity.getModifiedBy())
                .deletedAt(entity.getDeletedAt())
                .deletedBy(entity.getDeletedBy())
                .build();
    }

    public AnswerOptionEntity toEntity(AnswerOption domain, QuestionEntity question) {
        if (domain == null) return null;

        AnswerOptionEntity entity = AnswerOptionEntity.builder()
                .id(domain.getId())
                .uuid(domain.getUuid())
                .question(question)
                .content(domain.getContent())
                .isCorrect(domain.getIsCorrect())
                .order(domain.getOrder())
                .status(domain.getStatus().name())
                .build();

        entity.setCreatedBy(domain.getCreatedBy());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setModifiedAt(domain.getUpdatedAt());
        entity.setModifiedBy(domain.getUpdatedBy());
        entity.setDeletedAt(domain.getDeletedAt());
        entity.setDeletedBy(domain.getDeletedBy());

        return entity;
    }

    public void updateEntityFromDomain(AnswerOption domain, AnswerOptionEntity entity) {
        entity.setContent(domain.getContent());
        entity.setIsCorrect(domain.getIsCorrect());
        entity.setOrder(domain.getOrder());
        entity.setStatus(domain.getStatus().name());
        entity.setModifiedBy(domain.getUpdatedBy());
        entity.setModifiedAt(domain.getUpdatedAt());
        entity.setDeletedBy(domain.getDeletedBy());
        entity.setDeletedAt(domain.getDeletedAt());
    }
}
