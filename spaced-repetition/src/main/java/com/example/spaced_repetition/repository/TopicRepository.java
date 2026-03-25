package com.example.spaced_repetition.repository;

import com.example.spaced_repetition.model.entity.TopicToRepeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TopicRepository extends JpaRepository<TopicToRepeat, Integer> {
    List<TopicToRepeat> findByNextRepetitionBefore(LocalDateTime date);
}
