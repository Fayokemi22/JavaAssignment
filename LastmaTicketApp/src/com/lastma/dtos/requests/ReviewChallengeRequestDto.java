package com.lastma.dtos.requests;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ReviewChallengeRequestDto {
    private String status;
    private String decisionNotes;
    private String reviewedByOfficerId;
}
