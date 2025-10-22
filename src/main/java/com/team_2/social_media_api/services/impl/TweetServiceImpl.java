package com.team_2.social_media_api.services.impl;

import com.team_2.social_media_api.dtos.*;
import com.team_2.social_media_api.entities.*;
import com.team_2.social_media_api.exceptions.BadRequestException;
import com.team_2.social_media_api.exceptions.NotAuthorizedException;
import com.team_2.social_media_api.exceptions.NotFoundException;
import com.team_2.social_media_api.mappers.TweetMapper;
import com.team_2.social_media_api.mappers.UserMapper;
import com.team_2.social_media_api.repositories.TweetRepository;
import com.team_2.social_media_api.repositories.UserRepository;
import com.team_2.social_media_api.repositories.HashtagRepository;
import com.team_2.social_media_api.services.TweetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl {
	private final TweetRepository tweetRepository;
    private final UserRepository userRepository;
    private final HashtagRepository hashtagRepository;
    private final TweetMapper tweetMapper;
    private final UserMapper userMapper;
    

	private static final Pattern MENTION_PATTERN = Pattern.compile("@(\\w+)");
	private static final Pattern HASHTAG_PATTERN = Pattern.compile("#(\\w+)");

    // GET /tweets
    @Override
    public List<TweetResponseDto> getAllTweets() {
        return tweetRepository.findAllByDeletedFalseOrderByPostedDesc()
                .stream()
                .map(tweetMapper::entityToDto)
                .collect(Collectors.toList());
    }

    // POST /tweets
    @Override
    public TweetResponseDto createTweet(TweetRequestDto requestDto) {
        if (requestDto == null || requestDto.getCredentials() == null || requestDto.getContent() == null) {
            throw new BadRequestException("Tweet content and credentials required.");
        }

        User author = validateUser(requestDto.getCredentials());
        Tweet tweet = new Tweet();

        tweet.setAuthor(author);
        tweet.setContent(requestDto.getContent());
        tweet.setPosted(LocalDateTime.now());
        tweet.setDeleted(false);

        processTweetContent(tweet);

        Tweet savedTweet = tweetRepository.saveAndFlush(tweet);
        return tweetMapper.entityToDto(savedTweet);
    }

    // GET /tweets/{id}
    @Override
    public TweetResponseDto getTweetById(Long id) {
        Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Tweet not found."));
        return tweetMapper.entityToDto(tweet);
    }
    
    // POST /tweets/{id}/like
    @Override
    public void likeTweet(Long id, CredentialsDto credentialsDto) {
        if (credentialsDto == null) {
            throw new BadRequestException("Credentials required.");
        }

        Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Tweet not found or deleted."));

        User user = validateUser(credentialsDto);

        if (tweet.getLikedBy().contains(user)) {
            return;
        }

        tweet.getLikedBy().add(user);
        tweetRepository.saveAndFlush(tweet);
    }

    // POST /tweets/{id}/reply
    @Override
    public TweetResponseDto replyToTweet(Long id, TweetRequestDto requestDto) {
        if (requestDto == null || requestDto.getCredentials() == null || requestDto.getContent() == null) {
            throw new BadRequestException("Reply content and credentials required.");
        }

        Tweet parent = tweetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Tweet not found or deleted."));

        User author = validateUser(requestDto.getCredentials());

        Tweet reply = new Tweet();
        reply.setAuthor(author);
        reply.setContent(requestDto.getContent());
        reply.setPosted(LocalDateTime.now());
        reply.setDeleted(false);
        reply.setInReplyTo(parent);

        processTweetContent(reply);

        Tweet savedReply = tweetRepository.saveAndFlush(reply);
        return tweetMapper.entityToDto(savedReply);
    }
    
    // GET /tweets/{id}/likes
    @Override
    public List<UserResponseDto> getLikes(Long id) {
        Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Tweet not found or deleted."));

        return tweet.getLikedBy()
                .stream()
                .filter(user -> !user.isDeleted())
                .map(userMapper::entityToDto)
                .collect(Collectors.toList());
    }
    
    // GET /tweets/{id}/replies
    @Override
    public List<TweetResponseDto> getReplies(Long id) {
        Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Tweet not found or deleted."));

        return tweetRepository.findAllByInReplyToAndDeletedFalse(tweet)
                .stream()
                .map(tweetMapper::entityToDto)
                .collect(Collectors.toList());
    }
    
    // HELPER: Validate User Credentials
    private User validateUser(CredentialsDto credentials) {
        User user = userRepository.findByCredentialsUsernameIgnoreCase(credentials.getUsername())
                .orElseThrow(() -> new NotAuthorizedException("User not found."));

        if (!user.getCredentials().getPassword().equals(credentials.getPassword())) {
            throw new NotAuthorizedException("Invalid password.");
        }

        if (user.isDeleted()) {
            throw new NotAuthorizedException("User is deleted or inactive.");
        }

        return user;
    }
    
    // HELPER: Process mentions and hashtags in tweet content
    private void processTweetContent(Tweet tweet) {

        String content = tweet.getContent();
        if (content == null || content.isBlank()) return;

        Matcher mentionMatcher = MENTION_PATTERN.matcher(content);
        while (mentionMatcher.find()) {
            String username = mentionMatcher.group(1);
            userRepository.findByCredentialsUsernameIgnoreCase(username)
                    .ifPresent(user -> tweet.getMentionedUsers().add(user));
        }

        Matcher hashtagMatcher = HASHTAG_PATTERN.matcher(content);
        while (hashtagMatcher.find()) {
            String label = hashtagMatcher.group(1).toLowerCase();

            Hashtag hashtag = hashtagRepository.findByLabelIgnoreCase(label)
                    .orElseGet(() -> {
                        Hashtag newTag = new Hashtag();
                        newTag.setLabel(label);
                        newTag.setFirstUsed(LocalDateTime.now());
                        return newTag;
                    });

            hashtag.setLastUsed(LocalDateTime.now());
            hashtagRepository.saveAndFlush(hashtag);

            tweet.getHashtags().add(hashtag);
        }
    }
}
