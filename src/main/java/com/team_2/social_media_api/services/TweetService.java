package com.team_2.social_media_api.services;

import java.util.List;
import com.team_2.social_media_api.dtos.*;

public interface TweetService {
	TweetResponseDto createTweet(TweetRequestDto requestDto);

	List<TweetResponseDto> getAllTweets();

	TweetResponseDto replyToTweet(Long id, TweetRequestDto requestDto);

	TweetResponseDto repostTweet(Long id, CredentialsDto credentialsDto);


	TweetResponseDto deleteTweet(Long id, CredentialsDto credentials);

	void likeTweet(Long tweetId, CredentialsDto credentials);

	List<TweetResponseDto> getUserTweets(String username);

	List<HashtagDto> getTweetTags(Long id);

	List<TweetResponseDto> getTweetReposts(Long id);

	List<UserResponseDto> getTweetMentions(Long id);


	List<TweetResponseDto> getUserMentions(String username);

	TweetResponseDto getTweetById(Long id);

	List<UserResponseDto> getLikes(Long id);

	List<TweetResponseDto> getReplies(Long id);

	ContextDto getTweetContext(Long id);
}
