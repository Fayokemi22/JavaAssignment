package com.lastma.dtos.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewChallengeResponseDto {
    private String id;
    private String ticketId;
    private String reason;
    private String status;
    private String decisionNotes;
    private String reviewedByOfficerId;
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;
}
