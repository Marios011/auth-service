package com.restaurant.authservice.controller;


import com.restaurant.authservice.model.dtos.LoginUserDto;
import com.restaurant.authservice.model.dtos.RegisterUserDto;
import com.restaurant.authservice.model.dtos.UserDto;
import com.restaurant.authservice.model.entities.User;
import com.restaurant.authservice.responses.LoginResponse;
import com.restaurant.authservice.services.AuthenticationService;
import com.restaurant.authservice.services.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationService authenticationService;
    private final JwtService jwtService;

    public AuthController(AuthenticationService authenticationService, JwtService jwtService) {
        this.authenticationService = authenticationService;
        this.jwtService = jwtService;
    }


    @PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody RegisterUserDto registerUser){

        User newUser = authenticationService.signup(registerUser);

        return  ResponseEntity.ok(newUser);
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginUserDto loginUser){
        User authenticatedUser = authenticationService.authenticate(loginUser);

        UserDto user = UserDto.builder()
                .username(authenticatedUser.getUsername())
                .role(authenticatedUser.getRole().name())
                .build();


        String jwtToken = jwtService.generateToken(
                Map.of("role", authenticatedUser.getRole().name()),authenticatedUser);

        LoginResponse loginResponse = LoginResponse.builder()
                .user(user)
                .token(jwtToken)
                .expiresIn(jwtService.getExpirationTime())
                .build();


        return ResponseEntity.ok(loginResponse);
    }


    @GetMapping("/profile")
    public ResponseEntity<UserDto> authenticatedUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = (User) authentication.getPrincipal();

        UserDto user = UserDto.builder()
                .username(currentUser.getUsername())
                .role(currentUser.getRole().name())
                .build();

        return ResponseEntity.ok(user);
    }


}
