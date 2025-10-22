package com.team_2.social_media_api.services.impl;

import com.team_2.social_media_api.dtos.ContextDto;
import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.services.TweetService;
import org.springframework.stereotype.Service;

@Service
public class TweetServiceImpl implements TweetService {

    public TweetResponseDto repostTweet(Long id, CredentialsDto credentialsDto) {
        return null;
    }

    public TweetResponseDto deleteTweet(Long id, CredentialsDto credentialsDto) {
        return null;
    }

    public ContextDto getTweetContext(Long id) {
        return null;
    }

}
