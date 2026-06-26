package com.co.tech.prot.application.service;

import com.co.tech.prot.application.dto.ApiResponse;
import com.co.tech.prot.application.dto.AuthRequestDto;
import com.co.tech.prot.application.dto.AuthResponseDto;
import com.co.tech.prot.application.exception.CustomException;
import com.co.tech.prot.application.mapper.UserMapper;
import com.co.tech.prot.domain.model.User;
import com.co.tech.prot.domain.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

@Slf4j
@Service
public class AuthApplicationService {
    private final UserService userService;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthApplicationService(UserService userService, UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public ApiResponse<AuthResponseDto> register(@RequestBody AuthRequestDto dto){
        try {
            if(userService.existsByUsername(dto.getUsername())) {
                throw new CustomException("The username already exists", null, HttpStatus.CONFLICT);
            }

            User scanUser = userMapper.toDomain(dto);
            scanUser.setPassword(passwordEncoder.encode(dto.getPassword()));
            scanUser.setAccountNonExpired(true);
            scanUser.setAccountNonLocked(true);
            scanUser.setCredentialsNonExpired(true);
            scanUser.setEnabled(true);
            scanUser.setAuthorities(null);

            User newUser = userService.create(scanUser);

            return ApiResponse.<AuthResponseDto>builder()
                    .message("Success")
                    .data(userMapper.toDto(newUser))
                    .build();
        } catch (CustomException e) {
            log.warn(e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new CustomException("Error creating user", e.getMessage());
        }
    }
}
