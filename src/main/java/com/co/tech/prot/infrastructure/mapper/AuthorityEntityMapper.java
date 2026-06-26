package com.co.tech.prot.infrastructure.mapper;

import com.co.tech.prot.domain.model.UserAuthority;
import com.co.tech.prot.infrastructure.entity.AuthorityEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthorityEntityMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "authority", target = "authority")
    UserAuthority toDomain(AuthorityEntity user);
}
