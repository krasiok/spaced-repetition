package com.example.spaced_repetition.service;

import com.example.spaced_repetition.model.entity.TopicToRepeat;
import com.example.spaced_repetition.model.enums.ForgettingCurve;
import com.example.spaced_repetition.repository.TopicRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TopicServiceTest {

    @Mock
    private TopicRepository topicRepository;

    @InjectMocks
    private TopicService topicService;

    @Test
    void processSuccessfulRepetition_ShouldAdvanceCurveAndSave() {

        int testTopicId = 1;
        TopicToRepeat testTopic = new TopicToRepeat();
        testTopic.setForgettingCurve(ForgettingCurve.FIRST_REP);

        when(topicRepository.findById(testTopicId)).thenReturn(Optional.of(testTopic));

        topicService.processSuccessfulRepetition(testTopicId);

        assertEquals(ForgettingCurve.SECOND_REP, testTopic.getForgettingCurve());

        verify(topicRepository).save(testTopic);
    }
}