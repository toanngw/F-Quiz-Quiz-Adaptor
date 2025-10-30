package com.example.quiz_adaptor.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuizResponse {
    private Long id;
    private Long attemptId;
    private Long questionId;
    private Long answerOptionId;
    private String answerText;
    private Boolean isCorrect;
    private BigDecimal pointsEarned;
    private Integer timeSpent;
    private LocalDateTime createdAt;
}