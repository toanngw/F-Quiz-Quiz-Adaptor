package com.example.quiz_adaptor.repository;

import com.example.quiz_adaptor.entity.QuizEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface QuizRepository extends JpaRepository<QuizEntity, Long> {

    Optional<QuizEntity> findByUuid(UUID uuid);

    @Query("SELECT q FROM QuizEntity q WHERE q.deletedAt IS NULL")
    Page<QuizEntity> findAllActive(Pageable pageable);

    @Query("SELECT q FROM QuizEntity q WHERE q.status = :status AND q.deletedAt IS NULL")
    Page<QuizEntity> findByStatus(@Param("status") String status, Pageable pageable);

    @Query("SELECT q FROM QuizEntity q WHERE q.quizType = :type AND q.deletedAt IS NULL")
    Page<QuizEntity> findByQuizType(@Param("type") String type, Pageable pageable);

    @Query("SELECT q FROM QuizEntity q WHERE q.createdBy = :userId AND q.deletedAt IS NULL")
    Page<QuizEntity> findByCreatedBy(@Param("userId") UUID userId, Pageable pageable);

    @Query("SELECT q FROM QuizEntity q WHERE " +
            "(:title IS NULL OR LOWER(q.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
            "(:type IS NULL OR q.quizType = :type) AND " +
            "(:status IS NULL OR q.status = :status) AND " +
            "q.deletedAt IS NULL")
    Page<QuizEntity> searchQuizzes(
            @Param("title") String title,
            @Param("type") String type,
            @Param("status") String status,
            Pageable pageable
    );

    @Query("SELECT COUNT(q) FROM QuizEntity q WHERE q.createdBy = :userId AND q.deletedAt IS NULL")
    long countByCreatedBy(@Param("userId") UUID userId);

    @Query("SELECT q FROM QuizEntity q LEFT JOIN FETCH q.questions WHERE q.uuid = :uuid AND q.deletedAt IS NULL")
    Optional<QuizEntity> findByUuidWithQuestions(@Param("uuid") UUID uuid);
}

