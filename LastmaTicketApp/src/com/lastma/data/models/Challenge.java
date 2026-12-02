package com.lastma.data.models;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
@Setter
@Getter

public class Challenge {
    @Id
    private String id;
    private String ticketId;
    private String reason;
    private String status;
    private String decisionNotes;
    private String reviewedByOfficerId;
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;

}
