package com.co.tech.prot.web.controller;

import com.co.tech.prot.application.dto.ApiResponse;
import com.co.tech.prot.application.dto.AuthRequestDto;
import com.co.tech.prot.application.dto.AuthResponseDto;
import com.co.tech.prot.application.service.AuthApplicationService;
import com.co.tech.prot.domain.model.User;
import com.co.tech.prot.web.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AuthController {
    private final AuthApplicationService authApplicationService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Autowired
    public AuthController(AuthApplicationService authApplicationService, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.authApplicationService = authApplicationService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponseDto>> login(@RequestBody AuthRequestDto dto){
        UsernamePasswordAuthenticationToken login = new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword());
        Authentication auth = authenticationManager.authenticate(login);
        User user = (User) auth.getPrincipal();
        assert user != null;
        AuthResponseDto authResponse = new AuthResponseDto(user.getId(), user.getUsername(), jwtUtil.create(user.getUsername()));
        return ResponseEntity.ok(new ApiResponse<>("Success", authResponse));
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<AuthResponseDto>> create(@RequestBody AuthRequestDto dto){
        ApiResponse<AuthResponseDto> response = authApplicationService.register(dto);
        response.getData().setToken(jwtUtil.create(dto.getUsername()));
        return ResponseEntity.ok(response);
    }
}
