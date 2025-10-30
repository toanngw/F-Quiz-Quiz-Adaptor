package com.example.quiz_adaptor.repository;

import com.example.quiz_adaptor.entity.QuizResponseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizResponseRepository extends JpaRepository<QuizResponseEntity, Long> {

    @Query("SELECT qr FROM QuizResponseEntity qr WHERE qr.attempt.id = :attemptId ORDER BY qr.question.order")
    List<QuizResponseEntity> findByAttemptIdOrderByQuestionOrder(@Param("attemptId") Long attemptId);

    @Query("SELECT qr FROM QuizResponseEntity qr WHERE qr.attempt.id = :attemptId")
    List<QuizResponseEntity> findByAttemptId(@Param("attemptId") Long attemptId);

    @Query("SELECT qr FROM QuizResponseEntity qr WHERE qr.attempt.id = :attemptId AND qr.question.id = :questionId")
    Optional<QuizResponseEntity> findByAttemptIdAndQuestionId(
            @Param("attemptId") Long attemptId,
            @Param("questionId") Long questionId
    );

    @Query("SELECT COUNT(qr) FROM QuizResponseEntity qr WHERE qr.attempt.id = :attemptId AND qr.isCorrect = true")
    long countCorrectResponsesByAttemptId(@Param("attemptId") Long attemptId);

    @Query("SELECT SUM(qr.pointsEarned) FROM QuizResponseEntity qr WHERE qr.attempt.id = :attemptId")
    Double sumPointsEarnedByAttemptId(@Param("attemptId") Long attemptId);

    @Query("SELECT COUNT(qr) FROM QuizResponseEntity qr WHERE qr.attempt.id = :attemptId")
    long countByAttemptId(@Param("attemptId") Long attemptId);
}
