package com.example.quiz_adaptor.domain;

import com.example.quiz_adaptor.util.enums.QuizDifficulty;
import com.example.quiz_adaptor.util.enums.QuizStatus;
import com.example.quiz_adaptor.util.enums.QuizType;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Quiz {
    private Long id;
    private UUID uuid;
    private String title;
    private String description;
    private Integer duration;
    private QuizDifficulty difficulty;
    private QuizType quizType;
    private Integer maxAttempts;
    private Boolean showCorrectAnswers;
    private Boolean shuffleQuestions;
    private Boolean shuffleOptions;
    private Boolean generateFact;
    private QuizStatus status;
    private UUID createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
    private UUID modifiedBy;
    private LocalDateTime deletedAt;
    private UUID deletedBy;
}
