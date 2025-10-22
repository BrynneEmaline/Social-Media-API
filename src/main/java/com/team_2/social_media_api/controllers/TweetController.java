package com.team_2.social_media_api.controllers;


import com.team_2.social_media_api.dtos.TweetRequestDto;
import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.dtos.UserResponseDto;
import com.team_2.social_media_api.services.TweetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tweets")
public class TweetController {

    private final TweetService tweetService;
    
    public TweetController(TweetService tweetService) {
        this.tweetService = tweetService;
    }

    // GET /tweets
    @GetMapping
    public List<TweetResponseDto> getAllTweets() {
        return tweetService.getAllTweets();
    }

    // POST /tweets
    @PostMapping
    public TweetResponseDto createTweet(@RequestBody TweetRequestDto tweetRequestDto) {
        return tweetService.createTweet(tweetRequestDto);
    }

    // GET /tweets/{id}
    @GetMapping("/{id}")
    public TweetResponseDto getTweetById(@PathVariable Long id) {
        return tweetService.getTweetById(id);
    }

    // DELETE /tweets/{id}
    @DeleteMapping("/{id}")
    public TweetResponseDto deleteTweet(
            @PathVariable Long id,
            @RequestBody CredentialsDto credentialsDto
    ) {
        return tweetService.deleteTweet(id, credentialsDto);
    }

    // POST /tweets/{id}/like
    @PostMapping("/{id}/like")
    public void likeTweet(
            @PathVariable Long id,
            @RequestBody CredentialsDto credentialsDto
    ) {
        tweetService.likeTweet(id, credentialsDto);
    }

    // POST /tweets/{id}/reply
    @PostMapping("/{id}/reply")
    public TweetResponseDto replyToTweet(
            @PathVariable Long id,
            @RequestBody TweetRequestDto tweetRequestDto
    ) {
        return tweetService.replyToTweet(id, tweetRequestDto);
    }

    // GET /tweets/{id}/likes
    @GetMapping("/{id}/likes")
    public List<UserResponseDto> getLikes(@PathVariable Long id) {
        return tweetService.getLikesForTweet(id);
    }

    // GET /tweets/{id}/replies
    @GetMapping("/{id}/replies")
    public List<TweetResponseDto> getReplies(@PathVariable Long id) {
        return tweetService.getRepliesForTweet(id);
    }
}
