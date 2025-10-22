package com.team_2.social_media_api.services.impl;

import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.dtos.UserRequestDto;
import com.team_2.social_media_api.dtos.UserResponseDto;
import com.team_2.social_media_api.services.UserService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        return null;
    }

    public UserResponseDto updateProfile(String username, UserRequestDto userRequestDto) {
        return null;
    }

    public UserResponseDto deleteUser(String username, CredentialsDto credentialsDto) {
        return null;
    }

    public UserResponseDto getUser(String username) {
        return null;
    }

    public void follow(String username, CredentialsDto credentialsDto) {

    }

    public List<UserResponseDto> getFollowers(String username) {
        return null;
    }

    public List<TweetResponseDto> getFeed(String username) {
        return null;
    }



}
