package com.team_2.social_media_api.services.impl;

import com.team_2.social_media_api.dtos.HashtagDto;
import com.team_2.social_media_api.dtos.TweetResponseDto;
import com.team_2.social_media_api.entities.Hashtag;
import com.team_2.social_media_api.entities.Tweet;
import com.team_2.social_media_api.exceptions.BadRequestException;
import com.team_2.social_media_api.exceptions.NotFoundException;
import com.team_2.social_media_api.mappers.HashtagMapper;
import com.team_2.social_media_api.mappers.TweetMapper;
import com.team_2.social_media_api.repositories.HashtagRepository;
import com.team_2.social_media_api.services.HashtagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HashtagServiceImpl implements HashtagService {

    private final HashtagRepository hashtagRepository;
    private final HashtagMapper hashtagMapper;
    private final TweetMapper tweetMapper;

    @Override
    public boolean hashtagExists(String label) {
        return hashtagRepository.existsByLabelIgnoreCase(label);
    }

    @Override
    public List<HashtagDto> getAllHashtags() {
        List<Hashtag> tags = hashtagRepository.findAll();
        return hashtagMapper.entitiesToDtos(tags);
    }

    @Override
    public HashtagDto getHashtag(String label) {
        if (label == null || label.isBlank()) {
            throw new BadRequestException("Label is required.");
        }
        Hashtag tag = hashtagRepository.findByLabelIgnoreCase(label)
                .orElseThrow(() -> new NotFoundException("Hashtag not found."));
        return hashtagMapper.entityToDto(tag);
    }

    @Override
    public HashtagDto createHashtag(String label) {
        if (label == null || label.isBlank()) {
            throw new BadRequestException("Label is required.");
        }
        Hashtag tag = hashtagRepository.findByLabelIgnoreCase(label)
                .orElseGet(() -> {
                    Hashtag h = new Hashtag();
                    h.setLabel(label.toLowerCase());
                    return h;
                });
        tag = hashtagRepository.saveAndFlush(tag);
        return hashtagMapper.entityToDto(tag);
    }

    @Override
    public List<TweetResponseDto> getTweetsByLabel(String label) {
        if (label == null || label.isBlank()) {
            throw new BadRequestException("Label is required.");
        }
        Hashtag tag = hashtagRepository.findByLabelIgnoreCase(label)
                .orElseThrow(() -> new NotFoundException("Hashtag not found."));
        return tag.getTweets().stream()
                .filter(t -> !t.isDeleted())
                .sorted(Comparator.comparing(Tweet::getPosted).reversed())
                .map(tweetMapper::entityToDto)
                .collect(Collectors.toList());
    }
}

