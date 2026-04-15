package com.app.service;

import com.app.entity.Quiz;
import com.app.feign.QuizFeignInterface;
import com.app.model.QuestionModel;
import com.app.model.UserResponse;
import com.app.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizFeignInterface feignInterface;

    @Autowired
    private QuizRepository quizRepository;

    public Quiz createQuiz(String category, Long noOfQ, String title) {
        List<Long> questionIds = feignInterface.generateQuestionsForQuiz(category, noOfQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questionIds);
        return quizRepository.save(quiz);
    }

    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id).orElse(null);
    }

    public List<QuestionModel> getQuizQuestions(Quiz quiz) {
        Optional<Quiz> quizOpt = quizRepository.findById(quiz.getId());
        List<QuestionModel> questions = null;
        if (quizOpt.isPresent()) {
            Quiz q = quizOpt.get();
            List<Long> questionIds = q.getQuestionIds();
            questions = feignInterface.getQuestions(questionIds).getBody();
        }
        return questions;

    }

    public Long calculateResult(Long quizId, List<UserResponse> userResponses) {
        Optional<Quiz> quizOpt = quizRepository.findById(quizId);
        Long score = 0L;
        if (quizOpt.isPresent()) {
            Quiz quiz = quizOpt.get();
            List<Long> questionIds = quiz.getQuestionIds();
            if (Objects.equals(questionIds.size(), userResponses.size())) {
                score = feignInterface.getScore(userResponses).getBody();
            }
        } else {
            throw new RuntimeException("Quiz not found");
        }
        return score;
    }

}
