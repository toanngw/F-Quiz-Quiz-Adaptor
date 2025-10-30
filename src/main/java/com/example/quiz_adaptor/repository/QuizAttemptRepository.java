package com.example.quiz_adaptor.repository;

import com.example.quiz_adaptor.entity.QuizAttemptEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttemptEntity, Long> {

    Optional<QuizAttemptEntity> findByUuid(UUID uuid);

    @Query("SELECT qa FROM QuizAttemptEntity qa WHERE qa.quiz.id = :quizId ORDER BY qa.createdAt DESC")
    Page<QuizAttemptEntity> findByQuizId(@Param("quizId") Long quizId, Pageable pageable);

    @Query("SELECT qa FROM QuizAttemptEntity qa WHERE qa.quiz.uuid = :quizUuid ORDER BY qa.createdAt DESC")
    Page<QuizAttemptEntity> findByQuizUuid(@Param("quizUuid") UUID quizUuid, Pageable pageable);

    @Query("SELECT qa FROM QuizAttemptEntity qa WHERE qa.nickname = :nickname ORDER BY qa.createdAt DESC")
    List<QuizAttemptEntity> findByNickname(@Param("nickname") String nickname);

    @Query("SELECT qa FROM QuizAttemptEntity qa WHERE qa.quiz.id = :quizId AND qa.status = :status")
    List<QuizAttemptEntity> findByQuizIdAndStatus(@Param("quizId") Long quizId, @Param("status") String status);

    @Query("SELECT qa FROM QuizAttemptEntity qa WHERE qa.quiz.uuid = :quizUuid AND qa.status = :status")
    List<QuizAttemptEntity> findByQuizUuidAndStatus(@Param("quizUuid") UUID quizUuid, @Param("status") String status);

    @Query("SELECT COUNT(qa) FROM QuizAttemptEntity qa WHERE qa.quiz.id = :quizId")
    long countByQuizId(@Param("quizId") Long quizId);

    @Query("SELECT COUNT(qa) FROM QuizAttemptEntity qa WHERE qa.quiz.uuid = :quizUuid")
    long countByQuizUuid(@Param("quizUuid") UUID quizUuid);

    @Query("SELECT COUNT(qa) FROM QuizAttemptEntity qa WHERE qa.quiz.id = :quizId AND qa.status = 'COMPLETED'")
    long countCompletedByQuizId(@Param("quizId") Long quizId);

    @Query("SELECT COUNT(qa) FROM QuizAttemptEntity qa WHERE qa.quiz.uuid = :quizUuid AND qa.status = 'COMPLETED'")
    long countCompletedByQuizUuid(@Param("quizUuid") UUID quizUuid);

    @Query("SELECT AVG(qa.score) FROM QuizAttemptEntity qa WHERE qa.quiz.id = :quizId AND qa.status = 'COMPLETED'")
    Double calculateAverageScoreByQuizId(@Param("quizId") Long quizId);

    @Query("SELECT AVG(qa.score) FROM QuizAttemptEntity qa WHERE qa.quiz.uuid = :quizUuid AND qa.status = 'COMPLETED'")
    Double calculateAverageScoreByQuizUuid(@Param("quizUuid") UUID quizUuid);

    @Query("SELECT AVG(qa.timeSpent) FROM QuizAttemptEntity qa WHERE qa.quiz.id = :quizId AND qa.status = 'COMPLETED'")
    Double calculateAverageTimeByQuizId(@Param("quizId") Long quizId);

    @Query("SELECT AVG(qa.timeSpent) FROM QuizAttemptEntity qa WHERE qa.quiz.uuid = :quizUuid AND qa.status = 'COMPLETED'")
    Double calculateAverageTimeByQuizUuid(@Param("quizUuid") UUID quizUuid);
}

