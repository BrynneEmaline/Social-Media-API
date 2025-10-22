package com.team_2.social_media_api.services;

import com.team_2.social_media_api.dtos.ContextDto;
import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;

public interface TweetService {
    TweetResponseDto repostTweet(Long id, CredentialsDto credentialsDto);

    TweetResponseDto deleteTweet(Long id, CredentialsDto credentialsDto);

    ContextDto getTweetContext(Long id);

}
