
package com.lastma.services;

import com.lastma.data.models.Challenge;
import com.lastma.data.repositories.ChallengeRepository;
import com.lastma.dtos.requests.ChallengeRequestDto;
import com.lastma.dtos.requests.ReviewChallengeRequestDto;
import com.lastma.dtos.response.ChallengeResponseDto;
import com.lastma.dtos.response.ReviewChallengeResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class ChallengeServiceImpl implements ChallengeService {

    private final ChallengeRepository repository;

    @Override
    public ChallengeResponseDto submitChallenge(ChallengeRequestDto request) {
        Challenge challenge = new Challenge();

        challenge.setTicketId(request.getTicketId());
        challenge.setReason(request.getReason());
        challenge.setSubmittedAt(LocalDateTime.now());

        repository.save(challenge);

        ChallengeResponseDto response = new ChallengeResponseDto();
        response.setId(challenge.getId());
        response.setTicketId(challenge.getTicketId());
        response.setReason(challenge.getReason());
        response.setStatus(challenge.getStatus());
        response.setSubmittedAt(challenge.getSubmittedAt());

        return response;
    }

    @Override
    public ReviewChallengeResponseDto reviewChallenge(ReviewChallengeRequestDto requestDto, String id) {
        Challenge challenge = repository.findById(id).orElse(null);

        if (challenge == null) {
            return null;
        }

        challenge.setStatus(requestDto.getStatus());
        challenge.setDecisionNotes(requestDto.getDecisionNotes());
        challenge.setReviewedByOfficerId(requestDto.getReviewedByOfficerId());
        challenge.setReviewedAt(LocalDateTime.now());

        repository.save(challenge);

        ReviewChallengeResponseDto response = new ReviewChallengeResponseDto();
        response.setId(challenge.getId());
        response.setTicketId(challenge.getTicketId());
        response.setReason(challenge.getReason());
        response.setStatus(challenge.getStatus());
        response.setDecisionNotes(challenge.getDecisionNotes());
        response.setReviewedByOfficerId(challenge.getReviewedByOfficerId());
        response.setSubmittedAt(challenge.getSubmittedAt());
        response.setReviewedAt(challenge.getReviewedAt());

        return response;
    }

    @Override
    public ReviewChallengeResponseDto viewChallenge(String id) {
        Challenge challenge = repository.findById(id).orElse(null);

        if (challenge == null) {
            return null;
        }

        ReviewChallengeResponseDto response = new ReviewChallengeResponseDto();
        response.setId(challenge.getId());
        response.setTicketId(challenge.getTicketId());
        response.setReason(challenge.getReason());
        response.setStatus(challenge.getStatus());
        response.setDecisionNotes(challenge.getDecisionNotes());
        response.setReviewedByOfficerId(challenge.getReviewedByOfficerId());
        response.setSubmittedAt(challenge.getSubmittedAt());
        response.setReviewedAt(challenge.getReviewedAt());

        return response;
    }
}
