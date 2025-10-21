package com.team_2.social_media_api.mappers;

import com.team_2.social_media_api.entities.Hashtag;
import com.team_2.social_media_api.entities.Profile;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    ProfileResponseDto entityToDto(Profile entity);

    Profile dtoToEntity(ProfileRequestDto profileRequestDto);

}
