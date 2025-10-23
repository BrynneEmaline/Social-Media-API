package com.team_2.social_media_api.services;

import java.util.List;
import java.util.Set;

import com.team_2.social_media_api.dtos.CredentialsDto;
import com.team_2.social_media_api.dtos.ProfileDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.dtos.UserRequestDto;
import com.team_2.social_media_api.dtos.UserResponseDto;

public interface UserService {
	List<UserResponseDto> getAllUsers();

	UserResponseDto createUser(CredentialsDto credentialsDto, ProfileDto profileDto);

	UserResponseDto getUserByUsername(String username);

	void followUser(CredentialsDto credentials, String usernameToFollow);

	void unfollowUser(CredentialsDto credentials, String usernameToUnfollow);

	List<UserResponseDto> getFollowing(String username);

	UserResponseDto updateUser(String username, CredentialsDto credentials, ProfileDto profileDto);

	UserResponseDto updateProfile(String username, UserRequestDto userRequestDto);

	UserResponseDto deleteUser(String username, CredentialsDto credentialsDto);


	void follow(String username, CredentialsDto credentialsDto);

	List<TweetResponseDto> getFeed(String username);

}
