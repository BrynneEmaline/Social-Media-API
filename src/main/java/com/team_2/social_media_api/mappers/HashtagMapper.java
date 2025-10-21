package com.team_2.social_media_api.mappers;

import com.team_2.social_media_api.entities.Hashtag;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HashtagMapper {

    HashtagResponseDto entityToDto(Hashtag entity);

    List<HashtagResponseDto> entitiesToDtos(List<Hashtag> entities);

    Hashtag dtoToEntity(HashtagRequestDto hashtagRequestDto);

}
