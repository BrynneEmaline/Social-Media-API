package com.team_2.social_media_api.services.impl;

import com.team_2.social_media_api.dtos.HashtagDto;
import com.team_2.social_media_api.entities.Hashtag;
import com.team_2.social_media_api.mappers.HashtagMapper;
import com.team_2.social_media_api.repositories.HashtagRepository;
import com.team_2.social_media_api.services.HashtagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HashtagServiceImpl {
	 private final HashtagRepository hashtagRepository;
	 private final HashtagMapper hashtagMapper;

	 @Override
	 public boolean existsByLabel(String label) {
	    return hashtagRepository.existsByLabelIgnoreCase(label);
	 }

	 @Override
	public List<HashtagDto> getAllTags() {
		 List<Hashtag> tags = hashtagRepository.findAll();
		 return hashtagMapper.entitiesToDtos(tags);
	}
}
