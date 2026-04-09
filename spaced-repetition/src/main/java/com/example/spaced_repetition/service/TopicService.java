package com.example.spaced_repetition.service;

import com.example.spaced_repetition.model.dto.TopicCreateRequest;
import com.example.spaced_repetition.model.entity.TopicToRepeat;
import com.example.spaced_repetition.model.enums.ForgettingCurve;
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

        newTopic.setForgettingCurve(ForgettingCurve.FIRST_REP);
        newTopic.setLastRepetition(LocalDateTime.now());
        newTopic.setNextRepetition(LocalDateTime.now().plusDays(ForgettingCurve.FIRST_REP.getRepetitionInterval()));

        topicRepository.save(newTopic);
    }


    public void processSuccessfulRepetition(int topicId){

        TopicToRepeat existingTopic = topicRepository.findById(topicId)
                .orElseThrow(() -> new RuntimeException("Topic not found"));

        ForgettingCurve nextCurve = existingTopic.getForgettingCurve().next();

        existingTopic.setForgettingCurve(nextCurve);
        existingTopic.setLastRepetition(LocalDateTime.now());
        existingTopic.setNextRepetition(LocalDateTime.now().plusDays(nextCurve.getRepetitionInterval()));

        topicRepository.save(existingTopic);
    }
}