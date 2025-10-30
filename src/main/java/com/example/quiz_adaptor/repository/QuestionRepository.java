package com.example.quiz_adaptor.repository;

import com.example.quiz_adaptor.entity.QuestionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuestionRepository extends JpaRepository<QuestionEntity, Long> {

    Optional<QuestionEntity> findByUuid(UUID uuid);

    @Query("SELECT q FROM QuestionEntity q WHERE q.quiz.id = :quizId AND q.deletedAt IS NULL ORDER BY q.order")
    List<QuestionEntity> findByQuizIdOrderByOrder(@Param("quizId") Long quizId);

    @Query("SELECT q FROM QuestionEntity q WHERE q.quiz.uuid = :quizUuid AND q.deletedAt IS NULL ORDER BY q.order")
    List<QuestionEntity> findByQuizUuidOrderByOrder(@Param("quizUuid") UUID quizUuid);

    @Query("SELECT q FROM QuestionEntity q WHERE q.quiz.id = :quizId AND q.status = :status AND q.deletedAt IS NULL")
    List<QuestionEntity> findByQuizIdAndStatus(@Param("quizId") Long quizId, @Param("status") String status);

    @Query("SELECT q FROM QuestionEntity q WHERE q.quiz.uuid = :quizUuid AND q.status = :status AND q.deletedAt IS NULL")
    List<QuestionEntity> findByQuizUuidAndStatus(@Param("quizUuid") UUID quizUuid, @Param("status") String status);

    @Query("SELECT COUNT(q) FROM QuestionEntity q WHERE q.quiz.id = :quizId AND q.deletedAt IS NULL")
    long countByQuizId(@Param("quizId") Long quizId);

    @Query("SELECT COUNT(q) FROM QuestionEntity q WHERE q.quiz.uuid = :quizUuid AND q.deletedAt IS NULL")
    long countByQuizUuid(@Param("quizUuid") UUID quizUuid);

    @Query("SELECT MAX(q.order) FROM QuestionEntity q WHERE q.quiz.id = :quizId")
    Integer findMaxOrderByQuizId(@Param("quizId") Long quizId);

    @Query("SELECT q FROM QuestionEntity q LEFT JOIN FETCH q.answerOptions WHERE q.uuid = :uuid AND q.deletedAt IS NULL")
    Optional<QuestionEntity> findByUuidWithAnswerOptions(@Param("uuid") UUID uuid);
}
