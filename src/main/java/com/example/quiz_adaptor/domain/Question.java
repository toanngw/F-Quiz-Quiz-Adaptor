package com.example.quiz_adaptor.domain;

import com.example.quiz_adaptor.util.enums.QuestionStatus;
import com.example.quiz_adaptor.util.enums.QuestionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    private Long id;
    private UUID uuid;
    private Long quizId;
    private String content;
    private QuestionType type;
    private Integer order;
    private Integer points;
    private Integer timeLimit;
    private QuestionStatus status;
    private UUID createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
    private UUID modifiedBy;
    private LocalDateTime deletedAt;
    private UUID deletedBy;

    @Builder.Default
    private List<AnswerOption> answerOptions = new ArrayList<>();

    public boolean isDeleted() {
        return deletedAt != null;
    }

    public boolean requiresAnswerOptions() {
        return type == QuestionType.MULTIPLE_CHOICE || type == QuestionType.TRUE_FALSE;
    }
}
