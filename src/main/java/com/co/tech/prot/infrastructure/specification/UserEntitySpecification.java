package com.co.tech.prot.infrastructure.specification;

import com.co.tech.prot.infrastructure.entity.UserEntity;
import org.springframework.data.jpa.domain.Specification;

public class UserEntitySpecification {

    private UserEntitySpecification() {
        throw new IllegalStateException("Utility class");
    }

    public static Specification<UserEntity> withUsername(String username) {
        return ((root, query, criteriaBuilder) ->  criteriaBuilder.equal(root.get("username"), username));
    }
}
