package com.example.spaced_repetition.service;

import com.example.spaced_repetition.model.dto.TopicCreateRequest;
import com.example.spaced_repetition.model.entity.TopicToRepeat;
import com.example.spaced_repetition.model.enums.TopicDifficulty;
import com.example.spaced_repetition.repository.TopicRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TopicService {
    private final TopicRepository topicRepository;

    TopicService(TopicRepository topicRepository){
        this.topicRepository = topicRepository;
    }

    public void createNewTopic(TopicCreateRequest request){
        TopicToRepeat newTopic = new TopicToRepeat();

        newTopic.setTopic(request.getTopic());
        newTopic.setDescription(request.getDescription());
        newTopic.setTopicDifficulty(request.getTopicDifficulty());

        newTopic.setRepetitionCounter(0);
        newTopic.setLastRepetition(LocalDateTime.now());
        newTopic.setLastRepetition(LocalDateTime.now().plusDays(1));

        topicRepository.save(newTopic);
    }
}
