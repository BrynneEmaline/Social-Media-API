package com.team_2.social_media_api.mappers;

import java.util.List;

import org.mapstruct.Mapper;

import com.team_2.social_media_api.dtos.UserRequestDto;
import com.team_2.social_media_api.dtos.UserResponseDto;
import com.team_2.social_media_api.entities.User;

@Mapper(componentModel = "spring", uses = { CredentialsMapper.class, ProfileMapper.class})
public interface UserMapper {

    UserResponseDto entityToDto(User entity);
    List<UserResponseDto> entitiesToDtos(List<User> entities);

    User dtoToEntity(UserRequestDto userRequestDto);

}
