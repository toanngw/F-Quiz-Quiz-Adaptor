package com.example.quiz_adaptor.repository;

import com.example.quiz_adaptor.entity.AnswerOptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AnswerOptionRepository extends JpaRepository<AnswerOptionEntity, Long> {

    Optional<AnswerOptionEntity> findByUuid(UUID uuid);

    @Query("SELECT a FROM AnswerOptionEntity a WHERE a.question.id = :questionId AND a.deletedAt IS NULL ORDER BY a.order")
    List<AnswerOptionEntity> findByQuestionIdOrderByOrder(@Param("questionId") Long questionId);

    @Query("SELECT a FROM AnswerOptionEntity a WHERE a.question.uuid = :questionUuid AND a.deletedAt IS NULL ORDER BY a.order")
    List<AnswerOptionEntity> findByQuestionUuidOrderByOrder(@Param("questionUuid") UUID questionUuid);

    @Query("SELECT a FROM AnswerOptionEntity a WHERE a.question.id = :questionId AND a.isCorrect = true AND a.deletedAt IS NULL")
    List<AnswerOptionEntity> findCorrectAnswersByQuestionId(@Param("questionId") Long questionId);

    @Query("SELECT COUNT(a) FROM AnswerOptionEntity a WHERE a.question.id = :questionId AND a.deletedAt IS NULL")
    long countByQuestionId(@Param("questionId") Long questionId);

    @Query("SELECT COUNT(a) FROM AnswerOptionEntity a WHERE a.question.uuid = :questionUuid AND a.deletedAt IS NULL")
    long countByQuestionUuid(@Param("questionUuid") UUID questionUuid);
}

