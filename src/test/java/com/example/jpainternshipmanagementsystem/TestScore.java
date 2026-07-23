package com.example.jpainternshipmanagementsystem;

import com.example.jpainternshipmanagementsystem.entity.Submission;
import com.example.jpainternshipmanagementsystem.repository.SubmissionRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestScore {
    @Autowired
    private SubmissionRepo submissionRepo;

    @Test
    void scoreValidation(){
        Submission submission = new Submission();
        submission.setScore(85);
        submissionRepo.save(submission);
    }
}
