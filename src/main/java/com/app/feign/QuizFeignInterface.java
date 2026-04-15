package com.app.feign;

import com.app.model.QuestionModel;
import com.app.model.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-MICROSERVICE")
public interface QuizFeignInterface {

    @GetMapping("/questions/generate")
    public ResponseEntity<List<Long>> generateQuestionsForQuiz(@RequestParam String category,
                                                               @RequestParam Long noOfQ);

    @PostMapping("/questions/getQuestions")
    public ResponseEntity<List<QuestionModel>> getQuestions(@RequestBody List<Long> questionIds);

    @PostMapping("/questions/checkScore")
    public ResponseEntity<Long> getScore(@RequestBody List<UserResponse> responses);
}
