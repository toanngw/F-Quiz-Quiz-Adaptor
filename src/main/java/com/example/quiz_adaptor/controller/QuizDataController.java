package com.example.quiz_adaptor.controller;

import com.example.quiz_adaptor.domain.*;
import com.example.quiz_adaptor.entity.QuizEntity;
import com.example.quiz_adaptor.mapper.QuizMapper;
import com.example.quiz_adaptor.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/data/quizzes")
@RequiredArgsConstructor
public class QuizDataController {

    private final QuizRepository quizRepository;
    private final QuizMapper quizMapper;

    @GetMapping
    public ResponseEntity<Page<Quiz>> findAll(Pageable pageable) {
        log.debug("Finding all quizzes");
        Page<Quiz> quizzes = quizRepository.findAllActive(pageable)
                .map(quizMapper::toDomain);
        return ResponseEntity.ok(quizzes);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<Quiz>> findByStatus(
            @PathVariable String status,
            Pageable pageable) {
        log.debug("Finding quizzes by status: {}", status);
        Page<Quiz> quizzes = quizRepository.findByStatus(status, pageable)
                .map(quizMapper::toDomain);
        return ResponseEntity.ok(quizzes);
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<Page<Quiz>> findByType(
            @PathVariable String type,
            Pageable pageable) {
        log.debug("Finding quizzes by type: {}", type);
        Page<Quiz> quizzes = quizRepository.findByQuizType(type, pageable)
                .map(quizMapper::toDomain);
        return ResponseEntity.ok(quizzes);
    }

    @GetMapping("/creator/{creatorId}")
    public ResponseEntity<Page<Quiz>> findByCreator(
            @PathVariable UUID creatorId,
            Pageable pageable) {
        log.debug("Finding quizzes by creator: {}", creatorId);
        Page<Quiz> quizzes = quizRepository.findByCreatedBy(creatorId, pageable)
                .map(quizMapper::toDomain);
        return ResponseEntity.ok(quizzes);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Quiz>> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status,
            Pageable pageable) {
        log.debug("Searching quizzes");
        Page<Quiz> quizzes = quizRepository.searchQuizzes(title, type, status, pageable)
                .map(quizMapper::toDomain);
        return ResponseEntity.ok(quizzes);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<Quiz> findByUuid(@PathVariable UUID uuid) {
        log.debug("Finding quiz by uuid: {}", uuid);
        return quizRepository.findByUuid(uuid)
                .map(quizMapper::toDomain)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Quiz> save(@RequestBody Quiz quiz) {
        log.info("Saving quiz: {}", quiz.getUuid());

        QuizEntity entity;
        if (quiz.getId() != null) {
            // Update existing
            entity = quizRepository.findById(quiz.getId())
                    .orElseThrow(() -> new RuntimeException("Quiz not found"));
            quizMapper.updateEntityFromDomain(quiz, entity);
        } else {
            // Create new
            entity = quizMapper.toEntity(quiz);
        }

        QuizEntity saved = quizRepository.save(entity);
        return ResponseEntity.ok(quizMapper.toDomain(saved));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteByUuid(
            @PathVariable UUID uuid,
            @RequestParam UUID deletedBy) {
        log.info("Deleting quiz: {}", uuid);

        QuizEntity entity = quizRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        entity.markAsDeleted(deletedBy);
        quizRepository.save(entity);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/creator/{creatorId}/count")
    public ResponseEntity<Long> countByCreator(@PathVariable UUID creatorId) {
        long count = quizRepository.countByCreatedBy(creatorId);
        return ResponseEntity.ok(count);
    }
}

