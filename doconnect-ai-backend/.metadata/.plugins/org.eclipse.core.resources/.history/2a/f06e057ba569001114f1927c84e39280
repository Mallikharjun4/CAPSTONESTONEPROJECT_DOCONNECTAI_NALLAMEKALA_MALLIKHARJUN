package com.doconnectai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doconnectai.entity.Question;

public interface QuestionRepository
        extends JpaRepository<Question, Long> {

    List<Question> findByTagsContaining(
            String tag);

    List<Question> findByTitleContainingIgnoreCase(
            String keyword);

    List<Question> findByDescriptionContainingIgnoreCase(
            String keyword);
}