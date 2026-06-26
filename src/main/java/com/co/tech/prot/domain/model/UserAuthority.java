package com.co.tech.prot.domain.model;

import com.co.tech.prot.shared.AuthorityEnum;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;

@Data
public class UserAuthority implements GrantedAuthority {
    private Long id;
    private AuthorityEnum authority;
    public String getAuthority() {
        return authority.name();
    }
}
