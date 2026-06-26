package com.co.tech.prot.infrastructure.repository;

import com.co.tech.prot.domain.model.User;
import com.co.tech.prot.domain.repository.UserRepository;
import com.co.tech.prot.infrastructure.crud.UserCrudRepository;
import com.co.tech.prot.infrastructure.entity.UserEntity;
import com.co.tech.prot.infrastructure.mapper.UserEntityMapper;
import com.co.tech.prot.infrastructure.specification.UserEntitySpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;

@Repository
public class UserDataRepository implements UserRepository {
    private final UserCrudRepository repository;
    private final UserEntityMapper mapper;

    @Autowired
    public UserDataRepository(UserCrudRepository repository, UserEntityMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public User findByUsername(String username) {
        Specification<UserEntity> spec = Specification
                .allOf(UserEntitySpecification.withUsername(username));
        return repository.findOne(spec)
                .map(mapper::toDomain)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }

    @Override
    public boolean existsByUsername(String username) {
        Specification<UserEntity> spec = Specification
                .allOf(UserEntitySpecification.withUsername(username));
        return repository.exists(spec);
    }

    @Override
    public User save(User scanUser) {
        UserEntity entity = mapper.toEntity(scanUser);
        UserEntity saved = repository.save(entity);
        return mapper.toDomain(saved);
    }
}
