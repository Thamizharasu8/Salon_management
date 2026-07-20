package com.saloon.manage.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saloon.manage.Entity.Feedback;
import com.saloon.manage.Service.Impl.FeedbackServiceImpl;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackServiceImpl feedbackService;

    // USER: give feedback for a completed appointment
    @PostMapping("/add")
    public ResponseEntity<Feedback> giveFeedback(@RequestBody Feedback feedback) {
        return ResponseEntity.ok(feedbackService.giveFeedback(feedback));
    }

    // ADMIN: view all customer feedback
    @GetMapping("/all")
    public ResponseEntity<List<Feedback>> getAllFeedback() {
        return ResponseEntity.ok(feedbackService.getAllFeedback());
    }

    // View feedback for a specific worker
    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<Feedback>> getFeedbackByWorker(@PathVariable Long workerId) {
        return ResponseEntity.ok(feedbackService.getFeedbackByWorker(workerId));
    }

    // View feedback given by a specific user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Feedback>> getFeedbackByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(feedbackService.getFeedbackByUser(userId));
    }
}
