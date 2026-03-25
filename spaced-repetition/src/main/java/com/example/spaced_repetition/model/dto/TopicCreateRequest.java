package com.example.spaced_repetition.model.dto;

import com.example.spaced_repetition.model.enums.TopicDifficulty;

public class TopicCreateRequest {
    private String topic;
    private String description;
    private TopicDifficulty topicDifficulty;

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public TopicDifficulty getTopicDifficulty() { return topicDifficulty; }
    public void setTopicDifficulty(TopicDifficulty topicDifficulty) { this.topicDifficulty = topicDifficulty; }
}