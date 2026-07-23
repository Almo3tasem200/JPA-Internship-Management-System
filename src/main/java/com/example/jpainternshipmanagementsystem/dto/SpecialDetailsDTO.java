package com.example.jpainternshipmanagementsystem.dto;

public class SpecialDetailsDTO {

    private String internName;
    private String internEmail;
    private String trackName;
    private String mentorName;

    public SpecialDetailsDTO(
            String internName,
            String internEmail,
            String trackName,
            String mentorName
    ) {
        this.internName = internName;
        this.internEmail = internEmail;
        this.trackName = trackName;
        this.mentorName = mentorName;
    }
}