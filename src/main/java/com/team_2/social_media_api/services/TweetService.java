package com.team_2.social_media_api.services;

import com.team_2.social_media_api.dtos.*;
import java.util.List;

public interface TweetService {


    List<TweetResponseDto> getAllTweets();
    TweetResponseDto createTweet(TweetRequestDto tweetRequestDto);
    TweetResponseDto getTweetById(Long id);
    TweetResponseDto deleteTweet(Long id, CredentialsDto credentialsDto);
    void likeTweet(Long id, CredentialsDto credentialsDto);
    TweetResponseDto replyToTweet(Long id, TweetRequestDto tweetRequestDto);
    List<UserResponseDto> getLikes(Long id);
    List<TweetResponseDto> getReplies(Long id);
    TweetResponseDto repostTweet(Long id, CredentialsDto credentialsDto);
    ContextDto getTweetContext(Long id);
}