package com.lastma.dtos.requests;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChallengeRequestDto {
    private String ticketId;
    private String reason;


}
