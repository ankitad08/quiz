package com.boot.quizapp.repository;

import com.boot.quizapp.model.QuizQuestion;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

@Repository
public class QuizRepository {

    private final JdbcTemplate jdbcTemplate;

    public QuizRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<QuizQuestion> getAllQuestions() {
        String sql = "select * from quiz_question";
        return jdbcTemplate.query(sql, (ResultSet rs, int rowNum) -> {
            QuizQuestion q = new QuizQuestion();
            q.setId(rs.getInt("id"));
            q.setQuestion(rs.getString("question"));
            q.setOptionA(rs.getString("option_a"));
            q.setOptionB(rs.getString("option_b"));
            q.setOptionC(rs.getString("option_c"));
            q.setOptionD(rs.getString("option_d"));
            q.setCorrectOption(rs.getString("correct_option"));
            return q;
        });
    }

    public QuizQuestion getQuestion(int id) {
        String sql = "select * from quiz_question where id=?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            QuizQuestion q = new QuizQuestion();
            q.setId(rs.getInt("id"));
            q.setQuestion(rs.getString("question"));
            q.setOptionA(rs.getString("option_a"));
            q.setOptionB(rs.getString("option_b"));
            q.setOptionC(rs.getString("option_c"));
            q.setOptionD(rs.getString("option_d"));
            q.setCorrectOption(rs.getString("correct_option"));
            return q;
        }, id);
    }

    public void insertQuestion(QuizQuestion q) {
        String sql = "insert into quiz_question (question, option_a, option_b, option_c, option_d, correct_option) values (?,?,?,?,?,?)";
        jdbcTemplate.update(sql,
                q.getQuestion(),
                q.getOptionA(),
                q.getOptionB(),
                q.getOptionC(),
                q.getOptionD(),
                q.getCorrectOption()
        );
    }

    // save the result
    public void saveResult(String username, int score, int total) {
        String sql = "insert into quiz_result (username, score, total, created_at) values (?, ?, ?, current_timestamp)";
        jdbcTemplate.update(sql, username, score, total);
    }
}
