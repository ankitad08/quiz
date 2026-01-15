package com.boot.quizapp.controller;

import com.boot.quizapp.model.QuizQuestion;
import com.boot.quizapp.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    @GetMapping("/questions")
    public List<Map<String, Object>> getQuiz() {
        return service.fetchQuestions();
    }

    @PostMapping("/submit")
    public ResponseEntity<?> submit(@RequestBody Map<String, Object> body) {

        String username = (String) body.get("username");
        Map<String, String> rawAnswers = (Map<String, String>) body.get("answers");

        if (rawAnswers == null || rawAnswers.isEmpty()) {
            return ResponseEntity.badRequest().body("No answers sent");
        }

        Map<Integer, String> answers = new HashMap<>();
        for (String key : rawAnswers.keySet()) {
            answers.put(Integer.parseInt(key), rawAnswers.get(key));
        }

        if (username != null && !username.trim().isEmpty()) {
            return ResponseEntity.ok(service.checkAnswers(username, answers));
        }

        return ResponseEntity.ok(service.checkAnswers(answers));
    }

    @PostMapping("/question")
    public ResponseEntity<String> add(@RequestBody QuizQuestion q) {
        service.addNewQuestion(q);
        return ResponseEntity.status(201).body("Added");
    }
}
