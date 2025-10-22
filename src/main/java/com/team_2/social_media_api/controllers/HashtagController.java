package com.team_2.social_media_api.controllers;


import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.services.HashtagService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tags")
public class HashtagController {

    private final HashtagService hashtagService;
    
    @GetMapping("/{label}")
    public List<TweetResponseDto> getTweetsByTag(@PathVariable String label) {
        return hashtagService.getTweetsByLabel(label);
    }

}
