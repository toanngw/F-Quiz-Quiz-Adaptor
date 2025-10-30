package com.example.quiz_adaptor.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "quizzes", indexes = {
        @Index(name = "idx_quiz_uuid", columnList = "quiz_uuid"),
        @Index(name = "idx_quiz_type", columnList = "quiz_type"),
        @Index(name = "idx_quiz_status", columnList = "status"),
        @Index(name = "idx_quiz_created_by", columnList = "created_by")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "quiz_id")
    private Long id;

    @Column(name = "quiz_uuid", unique = true, nullable = false, updatable = false, columnDefinition = "UNIQUEIDENTIFIER")
    private UUID uuid;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "description", columnDefinition = "NVARCHAR(MAX)")
    private String description;

    @Column(name = "duration")
    private Integer duration;

    @Column(name = "difficulty", length = 50)
    private String difficulty;

    @Column(name = "quiz_type", nullable = false, length = 30)
    private String quizType;

    @Column(name = "max_attempts")
    private Integer maxAttempts;

    @Column(name = "show_correct_answers")
    private Boolean showCorrectAnswers = true;

    @Column(name = "shuffle_questions")
    private Boolean shuffleQuestions = false;

    @Column(name = "shuffle_options")
    private Boolean shuffleOptions = false;

    @Column(name = "generate_fact")
    private Boolean generateFact = false;

    @Column(name = "status", length = 20)
    private String status = "DRAFT";

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<QuestionEntity> questions = new ArrayList<>();

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<QuizAttemptEntity> attempts = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (uuid == null) {
            uuid = UUID.randomUUID();
        }
    }
}
