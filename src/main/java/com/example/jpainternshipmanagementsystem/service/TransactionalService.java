package com.example.jpainternshipmanagementsystem.service;

import com.example.jpainternshipmanagementsystem.entity.Intern;
import com.example.jpainternshipmanagementsystem.entity.Mentor;
import com.example.jpainternshipmanagementsystem.repository.InternRepo;
import com.example.jpainternshipmanagementsystem.repository.MentorRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionalService {

    private final InternRepo internRepo;
    private final MentorRepo mentorRepo;

    public TransactionalService(InternRepo internRepo, MentorRepo mentorRepo) {
        this.internRepo = internRepo;

        this.mentorRepo = mentorRepo;
    }

    @Transactional
    public void changeMentor(int internId, int mentorId){

        Intern intern = internRepo.findById(internId).orElseThrow(() -> new RuntimeException("Intern not found"));
        Mentor mentor = mentorRepo.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("Mentor not found"));

        intern.setMentor(mentor);

        internRepo.save(intern); // it is optional because transactional methods don't need it
    }
}
