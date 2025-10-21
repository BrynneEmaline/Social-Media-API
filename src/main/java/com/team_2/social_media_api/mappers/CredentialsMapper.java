package com.team_2.social_media_api.mappers;

import com.team_2.social_media_api.entities.Credentials;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CredentialsMapper {

    CredentialsResponseDto entityToDto(Credentials entity);

    Credentials dtoToEntity(CredentialsRequestDto credentialsRequestDto);

}
