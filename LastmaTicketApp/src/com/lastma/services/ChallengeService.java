package com.lastma.services;

import com.lastma.dtos.requests.ChallengeRequestDto;
import com.lastma.dtos.requests.ReviewChallengeRequestDto;
import com.lastma.dtos.response.ChallengeResponseDto;
import com.lastma.dtos.response.ReviewChallengeResponseDto;

public interface ChallengeService {


     ChallengeResponseDto submitChallenge(ChallengeRequestDto request);
     ReviewChallengeResponseDto reviewChallenge (ReviewChallengeRequestDto requestDto, String id);
    ReviewChallengeResponseDto viewChallenge (String id);
}
