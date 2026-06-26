package com.co.tech.prot.infrastructure.mapper;

import com.co.tech.prot.domain.model.User;
import com.co.tech.prot.infrastructure.entity.UserEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {AuthorityEntityMapper.class})
public interface UserEntityMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "username", target = "username")
    @Mapping(source = "password", target = "password")
    @Mapping(source = "accountNonExpired", target = "accountNonExpired")
    @Mapping(source = "accountNonLocked", target = "accountNonLocked")
    @Mapping(source = "credentialsNonExpired", target = "credentialsNonExpired")
    @Mapping(source = "enabled", target = "enabled")
    @Mapping(source = "authorities", target = "authorities")
    User toDomain(UserEntity entity);

    @InheritInverseConfiguration
    UserEntity toEntity(User scanUser);
}
