package com.co.tech.prot.application.mapper;

import com.co.tech.prot.application.dto.AuthRequestDto;
import com.co.tech.prot.application.dto.AuthResponseDto;
import com.co.tech.prot.domain.model.User;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "username", target = "username")
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "accountNonExpired", ignore = true)
    @Mapping(target = "accountNonLocked", ignore = true)
    @Mapping(target = "credentialsNonExpired", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "authorities", ignore = true)
    User toDomain(AuthRequestDto dto);

    @InheritInverseConfiguration
    @Mapping(target = "token", ignore = true)
    AuthResponseDto toDto(User scanUser);
}
