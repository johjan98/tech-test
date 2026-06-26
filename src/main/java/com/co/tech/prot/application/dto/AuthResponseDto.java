package com.co.tech.prot.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class AuthResponseDto {
    private Long id;
    private String username;
    private String token;
}
