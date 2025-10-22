package com.team_2.social_media_api.controllers;

import com.team_2.social_media_api.dtos.HashtagDto;
import com.team_2.social_media_api.dtos.UserResponseDto;
import com.team_2.social_media_api.services.TweetService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tweets")
public class TweetController {

    private final TweetService tweetService;
    
    @GetMapping("/{id}/tags")
    public List<HashtagDto> getTweetTags(@PathVariable Long id) {
        return tweetService.getTweetTags(id);
    }
    
    @GetMapping("/{id}/mentions")
    public List<UserResponseDto> getTweetMentions(@PathVariable Long id) {
        return tweetService.getTweetMentions(id);
    }
}
