package com.restaurant.authservice.responses;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProfileResponse {

    private String username;
    private long expiresIn;

}
