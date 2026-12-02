package com.lastma.dtos.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChallengeResponseDto {
    private String id;
    private String ticketId;
    private String reason;
    private String status;
    private LocalDateTime submittedAt;
}
