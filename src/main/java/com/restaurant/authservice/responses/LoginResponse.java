package com.restaurant.authservice.responses;

import com.restaurant.authservice.model.dtos.UserDto;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {

    private String token;
    private UserDto user;
    private long expiresIn;

}
