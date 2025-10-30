package com.example.quiz_adaptor.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "questions", indexes = {
        @Index(name = "idx_question_uuid", columnList = "question_uuid"),
        @Index(name = "idx_question_quiz_id", columnList = "quiz_id"),
        @Index(name = "idx_question_order", columnList = "quiz_id, order"),
        @Index(name = "idx_question_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id")
    private Long id;

    @Column(name = "question_uuid", unique = true, nullable = false, updatable = false, columnDefinition = "UNIQUEIDENTIFIER")
    private UUID uuid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id", nullable = false)
    private QuizEntity quiz;

    @Column(name = "content", columnDefinition = "NVARCHAR(MAX)", nullable = false)
    private String content;

    @Column(name = "type", length = 30)
    private String type = "MULTIPLE_CHOICE";

    @Column(name = "[order]", nullable = false)
    private Integer order;

    @Column(name = "points")
    private Integer points = 1;

    @Column(name = "time_limit")
    private Integer timeLimit;

    @Column(name = "status", length = 20)
    private String status = "ACTIVE";

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<AnswerOptionEntity> answerOptions = new ArrayList<>();

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<QuizResponseEntity> responses = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (uuid == null) {
            uuid = UUID.randomUUID();
        }
    }
}
