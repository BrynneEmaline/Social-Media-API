package com.team_2.social_media_api.mappers;

import com.team_2.social_media_api.entities.Hashtag;
import com.team_2.social_media_api.entities.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = { CredentialsMapper.class, ProfileMapper.class})
public interface UserMapper {

    UserResponseDto entityToDto(User entity);
    List<UserResponseDto> entitiesToDtos(List<User> entities);

    User dtoToEntity(UserRequestDto userRequestDto);

}
