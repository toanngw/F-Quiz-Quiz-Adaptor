package com.example.quiz_adaptor.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "answer_options", indexes = {
        @Index(name = "idx_answer_uuid", columnList = "answer_option_uuid"),
        @Index(name = "idx_answer_question_id", columnList = "question_id"),
        @Index(name = "idx_answer_status", columnList = "status")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnswerOptionEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "answer_option_id")
    private Long id;

    @Column(name = "answer_option_uuid", unique = true, nullable = false, updatable = false, columnDefinition = "UNIQUEIDENTIFIER")
    private UUID uuid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private QuestionEntity question;

    @Column(name = "content", columnDefinition = "NVARCHAR(MAX)", nullable = false)
    private String content;

    @Column(name = "is_correct")
    private Boolean isCorrect = false;

    @Column(name = "[order]")
    private Integer order;

    @Column(name = "status", length = 20)
    private String status = "ACTIVE";

    @OneToMany(mappedBy = "answerOption", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<QuizResponseEntity> responses = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (uuid == null) {
            uuid = UUID.randomUUID();
        }
    }
}
