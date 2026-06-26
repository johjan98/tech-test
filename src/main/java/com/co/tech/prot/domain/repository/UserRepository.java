package com.co.tech.prot.domain.repository;

import com.co.tech.prot.domain.model.User;

public interface UserRepository {
    User findByUsername(String username);
    boolean existsByUsername(String username);
    User save(User scanUser);
}
