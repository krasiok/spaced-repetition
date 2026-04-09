package com.example.spaced_repetition.model.entity;

import com.example.spaced_repetition.model.enums.ForgettingCurve;
import com.example.spaced_repetition.model.enums.TopicDifficulty;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class TopicToRepeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int topicId;

    private String topic;
    private String description;
    @Enumerated(EnumType.STRING)
    private TopicDifficulty topicDifficulty;
//    private boolean isTopicRepeated;
    private int repetitionCounter;
    private LocalDateTime lastRepetition;
    private LocalDateTime nextRepetition;

    @Enumerated(EnumType.STRING)
    private ForgettingCurve forgettingCurve = ForgettingCurve.FIRST_REP;


    public TopicToRepeat() {}

    public ForgettingCurve getForgettingCurve() {
        return forgettingCurve;
    }

    public void setForgettingCurve(ForgettingCurve forgettingCurve) {
        this.forgettingCurve = forgettingCurve;
    }

    public int getTopicId() { return topicId; }
    public void setTopicId(int topicId) { this.topicId = topicId; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public TopicDifficulty getTopicDifficulty() { return topicDifficulty; }
    public void setTopicDifficulty(TopicDifficulty topicDifficulty) { this.topicDifficulty = topicDifficulty; }

//    public boolean isTopicRepeated() {
//        return isTopicRepeated;
//    }
//
//    public void setTopicRepeated(boolean topicRepeated) {
//        isTopicRepeated = topicRepeated;
//    }

    public int getRepetitionCounter() { return repetitionCounter; }
    public void setRepetitionCounter(int repetitionCounter) { this.repetitionCounter = repetitionCounter; }

    public LocalDateTime getLastRepetition() { return lastRepetition; }
    public void setLastRepetition(LocalDateTime lastRepetition) { this.lastRepetition = lastRepetition; }

    public LocalDateTime getNextRepetition() { return nextRepetition; }
    public void setNextRepetition(LocalDateTime nextRepetition) { this.nextRepetition = nextRepetition; }
}