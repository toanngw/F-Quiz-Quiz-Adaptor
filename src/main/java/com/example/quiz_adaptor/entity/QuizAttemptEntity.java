package com.example.quiz_adaptor.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "quiz_attempts", indexes = {
        @Index(name = "idx_attempt_uuid", columnList = "attempt_uuid"),
        @Index(name = "idx_attempt_quiz_id", columnList = "quiz_id"),
        @Index(name = "idx_attempt_nickname", columnList = "nickname"),
        @Index(name = "idx_attempt_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizAttemptEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attempt_id")
    private Long id;

    @Column(name = "attempt_uuid", unique = true, nullable = false, updatable = false, columnDefinition = "UNIQUEIDENTIFIER")
    private UUID uuid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private QuizEntity quiz;

    @Column(name = "nickname", nullable = false, length = 255)
    private String nickname;

    @Column(name = "status", length = 20)
    private String status = "IN_PROGRESS";

    @Column(name = "score", precision = 5, scale = 2)
    private BigDecimal score;

    @Column(name = "correct_answers")
    private Integer correctAnswers = 0;

    @Column(name = "total_questions")
    private Integer totalQuestions;

    @Column(name = "time_spent")
    private Integer timeSpent;

    @Column(name = "generated_fact", columnDefinition = "NVARCHAR(MAX)")
    private String generatedFact;

    @Column(name = "started_at", nullable = false)
    private LocalDateTime startedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "attempt", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<QuizResponseEntity> responses = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (uuid == null) {
            uuid = UUID.randomUUID();
        }
        if (startedAt == null) {
            startedAt = LocalDateTime.now();
        }
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }
}
