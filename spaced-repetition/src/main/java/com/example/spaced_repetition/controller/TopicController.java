package com.example.spaced_repetition.controller;

import com.example.spaced_repetition.model.dto.TopicCreateRequest;
import com.example.spaced_repetition.service.TopicService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/topics")
public class TopicController {
    private final TopicService topicService;

    TopicController(TopicService topicService){
        this.topicService = topicService;
    }

    @PostMapping
    public ResponseEntity<String> addTopic(@RequestBody TopicCreateRequest request){
        topicService.createNewTopic(request);

        return ResponseEntity.status(HttpStatus.CREATED).body("Topic successfully added to the database!");
    }

    @PutMapping("/{topicId}/repeat")
    public ResponseEntity<String> updateRepetitionCounter(@PathVariable int topicId){
        topicService.processSuccessfulRepetition(topicId);
        return ResponseEntity.ok("Repetition counter updated");
    }
}
