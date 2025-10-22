package com.team_2.social_media_api.services;

import java.util.List;

import com.team_2.social_media_api.dtos.ContextDto;
import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.HashtagDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.dtos.UserResponseDto;

public interface TweetService {
	TweetResponseDto createTweet(CredentialsDto credentials, String content);

	List<TweetResponseDto> getAllTweets();

	TweetResponseDto replyToTweet(CredentialsDto credentials, Long replyToId, String content);

	TweetResponseDto repostTweet(CredentialsDto credentials, Long repostId);

	ContextDto getContext(Long tweetId);

	TweetResponseDto deleteTweet(Long id, CredentialsDto credentials);

	void likeTweet(CredentialsDto credentials, Long tweetId);

	TweetResponseDto getTweet(Long id);

	List<TweetResponseDto> getUserTweets(String username);

	List<HashtagDto> getTweetTags(Long id);

	List<UserResponseDto> getTweetLikes(Long id);

	List<TweetResponseDto> getTweetReplies(Long id);

	List<TweetResponseDto> getTweetReposts(Long id);

	List<UserResponseDto> getTweetMentions(Long id);

	List<TweetResponseDto> getUserFeed(String username);

	List<TweetResponseDto> getUserMentions(String username);

}
