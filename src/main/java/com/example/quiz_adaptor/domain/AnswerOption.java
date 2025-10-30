package com.example.quiz_adaptor.domain;


import com.example.quiz_adaptor.util.enums.AnswerOptionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnswerOption {
    private Long id;
    private UUID uuid;
    private Long questionId;
    private String content;
    private Boolean isCorrect;
    private Integer order;
    private AnswerOptionStatus status;
    private UUID createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UUID updatedBy;
    private LocalDateTime deletedAt;
    private UUID deletedBy;

    public boolean isDeleted() {
        return deletedAt != null;
    }
}
