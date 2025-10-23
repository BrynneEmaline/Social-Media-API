package com.team_2.social_media_api.services.impl;

import com.team_2.social_media_api.dtos.ContextDto;
import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.entities.Tweet;
import com.team_2.social_media_api.entities.User;
import com.team_2.social_media_api.exceptions.BadRequestException;
import com.team_2.social_media_api.exceptions.NotAuthorizedException;
import com.team_2.social_media_api.exceptions.NotFoundException;
import com.team_2.social_media_api.mappers.TweetMapper;
import com.team_2.social_media_api.repositories.TweetRepository;
import com.team_2.social_media_api.repositories.UserRepository;
import com.team_2.social_media_api.services.TweetService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl implements TweetService {

    private final UserRepository userRepository;
    private final TweetRepository tweetRepository;
    private final TweetMapper tweetMapper;

    private void verifyCredentials(User user, CredentialsDto credentials) {

        if (credentials == null) {
            throw new NotAuthorizedException("Credentials required.");
        }

        if (!Objects.equals(credentials.getUsername(), user.getCredentials().getUsername())) {
            throw new NotAuthorizedException("Incorrect username for that account.");
        }

        if (!Objects.equals(credentials.getPassword(), user.getCredentials().getPassword())) {
            throw new NotAuthorizedException("Incorrect password for that account.");
        }
    }

    private Tweet getActiveById(Long id) {
        Tweet tweet = tweetRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tweet not found."));

        if (tweet.isDeleted()) {
            throw new BadRequestException("Tweet is inactive.");
        }

        return tweet;
    }

    @Override
    public TweetResponseDto repostTweet(Long id, CredentialsDto credentialsDto) {

        Tweet tweet = getActiveById(id);

        User repostAuthor = userRepository.findByCredentials_Username(credentialsDto.getUsername())
                        .orElseThrow(() -> new NotFoundException("User not found."));

        verifyCredentials(repostAuthor, credentialsDto);

        if (tweet.isDeleted()) {
            throw new BadRequestException("Tweet is deleted.");
        }

        Tweet repost = new Tweet();
        repost.setAuthor(repostAuthor);
        repost.setRepostOf(tweet);
        repost.setDeleted(false);
        repost.setContent(null);

        tweetRepository.saveAndFlush(repost);

        return tweetMapper.entityToDto(repost);

    }

    @Override
    public TweetResponseDto deleteTweet(Long id, CredentialsDto credentialsDto) {
        Tweet tweet = getActiveById(id);

        verifyCredentials(tweet.getAuthor(), credentialsDto);

        TweetResponseDto beforeDelete = tweetMapper.entityToDto(tweet);

        tweet.setDeleted(true);
        tweetRepository.saveAndFlush(tweet);

        return beforeDelete;
    }

    private List<Tweet> recursiveReplies(Tweet tweet) {
        List<Tweet> replies = new ArrayList<>();

        for (Tweet reply: tweet.getReplies()) {
            if (!reply.isDeleted()) {
                replies.add(reply);
            }

            replies.addAll(recursiveReplies(reply));
        }
        return replies;
    }

    @Override
    public ContextDto getTweetContext(Long id) {
        Tweet target = getActiveById(id);

        List<Tweet> before = new ArrayList<>();
        Tweet current = target.getInReplyTo();
        while (current != null) {
            if (!current.isDeleted()) {
                before.add(current);
            }
            current = current.getInReplyTo();
        }

        Collections.reverse(before);

        List<Tweet> after = recursiveReplies(target);

        ContextDto context = new ContextDto();
        context.setTarget(tweetMapper.entityToDto(target));
        context.setBefore(tweetMapper.entitiesToDtos(before));
        context.setAfter(tweetMapper.entitiesToDtos(after));

        return context;

    }
}
