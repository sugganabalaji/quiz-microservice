package com.app.controller;

import com.app.entity.Quiz;
import com.app.model.QuestionModel;
import com.app.model.QuizModel;
import com.app.model.UserResponse;
import com.app.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizModel model) {
        Quiz createdQuiz = quizService.createQuiz(model.getCategory(), model.getNoOfQ(), model.getTitle());
        return new ResponseEntity<>("Quiz Created with ID: " + createdQuiz.getId(), HttpStatus.CREATED);
    }

    @GetMapping("/get/{quizId}")
    public ResponseEntity<List<QuestionModel>> getQuestionsByQuizId(@PathVariable Long quizId) {
        Quiz quiz = quizService.getQuizById(quizId);
        if (quiz == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        List<QuestionModel> questions = quizService.getQuizQuestions(quiz);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    @PostMapping("/submit/{quizId}")
    public ResponseEntity<String> submitQuiz(@PathVariable Long quizId,
                                             @RequestBody List<UserResponse> userResponses) {
        Long score = quizService.calculateResult(quizId, userResponses);
        String response = String.format("""
                Your score: %d/%d
                Percentage: %.2f%%
                """, score, userResponses.size(), (score * 100.0) / userResponses.size());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
