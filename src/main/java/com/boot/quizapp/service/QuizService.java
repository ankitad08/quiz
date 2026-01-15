package com.boot.quizapp.service;

import com.boot.quizapp.model.QuizQuestion;
import com.boot.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {

    private final QuizRepository repo;

    public QuizService(QuizRepository repo) {
        this.repo = repo;
    }

    public List<Map<String, Object>> fetchQuestions() {

        List<Map<String, Object>> list = new ArrayList<>();
        List<QuizQuestion> dbList = repo.getAllQuestions();

        for (QuizQuestion q : dbList) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", q.getId());
            map.put("question", q.getQuestion());

            List<String> options = new ArrayList<>();
            options.add(q.getOptionA());
            options.add(q.getOptionB());
            options.add(q.getOptionC());
            options.add(q.getOptionD());

            map.put("options", options);
            list.add(map);
        }

        return list;
    }

    public Map<String, Integer> checkAnswers(Map<Integer, String> answers) {

        int score = 0;

        for (Integer qid : answers.keySet()) {
            QuizQuestion q = repo.getQuestion(qid);
            if (q.getCorrectOption().equalsIgnoreCase(answers.get(qid))) {
                score++;
            }
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("score", score);
        result.put("total", answers.size());
        return result;
    }

    public Map<String, Integer> checkAnswers(String username, Map<Integer, String> answers) {

        int score = 0;

        for (Integer qid : answers.keySet()) {
            QuizQuestion q = repo.getQuestion(qid);
            if (q.getCorrectOption().equalsIgnoreCase(answers.get(qid))) {
                score++;
            }
        }

        int total = answers.size();

        repo.saveResult(username, score, total);

        Map<String, Integer> result = new HashMap<>();
        result.put("score", score);
        result.put("total", total);
        return result;
    }

    public void addNewQuestion(QuizQuestion question) {

        String opt = question.getCorrectOption();
        if (!(opt.equals("A") || opt.equals("B") || opt.equals("C") || opt.equals("D"))) {
            throw new RuntimeException("Wrong option");
        }

        repo.insertQuestion(question);
    }
}
