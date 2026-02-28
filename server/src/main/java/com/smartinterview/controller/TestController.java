package com.smartinterview.controller;

import com.smartinterview.model.Test;
import com.smartinterview.repository.TestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
@CrossOrigin(origins = "http://localhost:3000")
public class TestController {

    @Autowired
    private TestRepository testRepository;

    @GetMapping
    public List<Test> getAllTests() {
        return testRepository.findAll();
    }

    @PostMapping
    public Test createTest(@RequestBody Test test) {
        // Link each question to the test before saving
        if (test.getQuestions() != null) {
            test.getQuestions().forEach(q -> q.setTest(test));
        }
        return testRepository.save(test);
    }
}