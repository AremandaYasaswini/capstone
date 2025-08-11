package com.klef.fsad.micro.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.greet.Feedback;


@CrossOrigin(origins = "*")
@RestController
public class FeedbackController {

    private List<Feedback> feedbackList = new ArrayList<>();

    @PostMapping("/feedback")
    public ResponseEntity<String> submitFeedback(@RequestParam String name, @RequestParam String message) {
        Feedback feedback = new Feedback(name, message);
        feedbackList.add(feedback);

        String htmlResponse = "<html>" +
                "<head><title>Feedback Submitted</title></head>" +
                "<body>" +
                "<h2>Thank you for your feedback!</h2>" +
                "<p><strong>Name:</strong> " + name + "</p>" +
                "<p><strong>Message:</strong> " + message + "</p>" +
                "<br>" +
                "<a href='http://localhost:8081/feedback.html'><button>Go to Form Again</button></a>" +
                "<br><br>" +
                "<a href='http://localhost:8081/view-feedbacks.html'><button>View All Feedbacks</button></a>" +
                "</body>" +
                "</html>";

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(htmlResponse);
    }
   
    @DeleteMapping("/feedback/delete")
    public ResponseEntity<String> deleteFeedback(@RequestParam String name) {
        for (Feedback feedback : feedbackList) {
            if (feedback.getName().equalsIgnoreCase(name)) {
                feedbackList.remove(feedback);
                return ResponseEntity.ok("Feedback deleted for " + name);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Feedback not found for " + name);
    }


    @GetMapping("/feedback/all")
    public List<Feedback> getAllFeedback() {
        return feedbackList;
    }
    
}
