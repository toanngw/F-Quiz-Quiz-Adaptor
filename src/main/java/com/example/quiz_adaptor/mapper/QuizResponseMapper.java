package com.example.quiz_adaptor.mapper;

import com.example.quiz_adaptor.domain.*;
import com.example.quiz_adaptor.entity.*;
import org.springframework.stereotype.Component;

@Component
public class QuizResponseMapper {

    public QuizResponse toDomain(QuizResponseEntity entity) {
        if (entity == null) return null;

        return QuizResponse.builder()
                .id(entity.getId())
                .attemptId(entity.getAttempt() != null ? entity.getAttempt().getId() : null)
                .questionId(entity.getQuestion() != null ? entity.getQuestion().getId() : null)
                .answerOptionId(entity.getAnswerOption() != null ? entity.getAnswerOption().getId() : null)
                .answerText(entity.getAnswerText())
                .isCorrect(entity.getIsCorrect())
                .pointsEarned(entity.getPointsEarned())
                .timeSpent(entity.getTimeSpent())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    public QuizResponseEntity toEntity(QuizResponse domain, QuizAttemptEntity attempt,
                                       QuestionEntity question, AnswerOptionEntity answerOption) {
        if (domain == null) return null;

        return QuizResponseEntity.builder()
                .id(domain.getId())
                .attempt(attempt)
                .question(question)
                .answerOption(answerOption)
                .answerText(domain.getAnswerText())
                .isCorrect(domain.getIsCorrect())
                .pointsEarned(domain.getPointsEarned())
                .timeSpent(domain.getTimeSpent())
                .createdAt(domain.getCreatedAt())
                .build();
    }
}
