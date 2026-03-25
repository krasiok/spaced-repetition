package com.example.spaced_repetition.model.entity;

import com.example.spaced_repetition.model.enums.TopicDifficulty;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class TopicToRepeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int topic_id;

    private String topic;
    private String description;
    @Enumerated(EnumType.STRING)
    private TopicDifficulty topicDifficulty;
    private int repetitionCounter;
    private LocalDateTime lastRepetition;
    private LocalDateTime nextRepetition;


    public TopicToRepeat() {}


    public int getTopic_id() { return topic_id; }
    public void setTopic_id(int topic_id) { this.topic_id = topic_id; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public TopicDifficulty getTopicDifficulty() { return topicDifficulty; }
    public void setTopicDifficulty(TopicDifficulty topicDifficulty) { this.topicDifficulty = topicDifficulty; }

    public int getRepetitionCounter() { return repetitionCounter; }
    public void setRepetitionCounter(int repetitionCounter) { this.repetitionCounter = repetitionCounter; }

    public LocalDateTime getLastRepetition() { return lastRepetition; }
    public void setLastRepetition(LocalDateTime lastRepetition) { this.lastRepetition = lastRepetition; }

    public LocalDateTime getNextRepetition() { return nextRepetition; }
    public void setNextRepetition(LocalDateTime nextRepetition) { this.nextRepetition = nextRepetition; }
}