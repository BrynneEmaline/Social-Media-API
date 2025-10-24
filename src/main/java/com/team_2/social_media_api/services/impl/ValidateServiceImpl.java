package com.team_2.social_media_api.services.impl;

import com.team_2.social_media_api.entities.User;
import com.team_2.social_media_api.repositories.HashtagRepository;
import com.team_2.social_media_api.repositories.UserRepository;
import com.team_2.social_media_api.services.ValidateService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ValidateServiceImpl implements ValidateService {
	private final HashtagRepository hashtagRepository;
	private final UserRepository userRepository;

	@Override
	public boolean tagExists(String label) {
		return hashtagRepository.findByLabelIgnoreCase(label).isPresent();
	}

	@Override
	public boolean usernameAvailable(String username) {
		User user = userRepository.findByCredentialsUsername(username);
		return user == null || user.isDeleted();
	}

	@Override
	public boolean usernameExists(String username) {
		User user = userRepository.findByCredentialsUsername(username);
		return user != null && !user.isDeleted();
	}

}
