package com.team_2.social_media_api.services.impl;

import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.dtos.UserRequestDto;
import com.team_2.social_media_api.dtos.UserResponseDto;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserServiceImpl {

    UserResponseDto createUser(UserRequestDto userRequestDto) {
        return null;
    }

    UserResponseDto updateProfile(String username, UserRequestDto userRequestDto) {
        return null;
    }

    UserResponseDto deleteUser(String username, CredentialsDto credentialsDto) {
        return null;
    }

    UserResponseDto getUser(String username) {
        return null;
    }

    void follow(String username, CredentialsDto credentialsDto) {

    }

    List<UserResponseDto> getFollowers(String username) {
        return null;
    }

    List<TweetResponseDto> getFeed(String username) {
        return null;
    }



}
