package com.example.jpainternshipmanagementsystem.repository;

import com.example.jpainternshipmanagementsystem.entity.Intern;
import com.example.jpainternshipmanagementsystem.entity.Mentor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MentorRepo extends JpaRepository<Mentor, Integer> {

    @Query("Select mentorName FROM Mentor ")
    List<Intern> findAllmentors();

}
