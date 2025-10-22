package com.team_2.social_media_api.services;

import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.dtos.UserRequestDto;
import com.team_2.social_media_api.dtos.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto createUser(UserRequestDto userRequestDto);

    UserResponseDto updateProfile(String username, UserRequestDto userRequestDto);

    UserResponseDto deleteUser(String username, CredentialsDto credentialsDto);

    UserResponseDto getUser(String username);

    void follow(String username, CredentialsDto credentialsDto);

    List<UserResponseDto> getFollowers(String username);

    List<TweetResponseDto> getFeed(String username);


}
