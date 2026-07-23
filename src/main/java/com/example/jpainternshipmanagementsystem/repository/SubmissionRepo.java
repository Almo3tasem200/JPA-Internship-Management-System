package com.example.jpainternshipmanagementsystem.repository;


import com.example.jpainternshipmanagementsystem.entity.Intern;
import com.example.jpainternshipmanagementsystem.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SubmissionRepo extends JpaRepository<Submission, Integer> {

    // submissions by intern
    @Query("select s from Submission s join fetch s.internProject ip join fetch ip.intern join fetch ip.project where s.internProject.intern.internName = :internName")
    List<Submission> findSubmissionsByInternName(@Param("internName") String internName);

    // submissions by project
    @Query("select s from Submission s join fetch s.internProject ip join fetch ip.intern join fetch ip.project where s.internProject.project.projectName = :projectName")
    List<Submission> findSubmissionsByProjectName(@Param("projectName") String projectName);

    // submissions with score greater than a given value
    @Query("select s from  Submission s join fetch s.internProject ip join fetch ip.intern join fetch ip.project where s.score > :score")
    List<Submission> findSubmissionsByScoreGreaterThanGiven(@Param("score") int score);


    // all submissions ordered by latest first
    @Query("select s from Submission s join fetch s.internProject ip join fetch ip.intern join fetch ip.project order by s.submitted_at desc ")
    List<Submission> findSubmissionsOrderByDesc(@Param("internName") String internName);

    // Write a JPQL query for submissions by intern email
    @Query("select s from Submission s join fetch s.internProject ip join fetch ip.intern join fetch ip.project where s.internProject.intern.internEmail = :internEmail")
    List<Submission> findSubmissionsByInternEmail(@Param("internEmail") String internEmail);

}
