package com.restaurant.authservice.services;


import com.restaurant.authservice.model.dtos.LoginUserDto;
import com.restaurant.authservice.model.dtos.RegisterUserDto;
import com.restaurant.authservice.model.entities.User;
import com.restaurant.authservice.repositories.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.restaurant.authservice.model.entities.Role;


@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }



    public User signup(RegisterUserDto registerUser){
        User user = User.builder()
                .name(registerUser.getName())
                .username(registerUser.getUsername())
                .password(passwordEncoder.encode(registerUser.getPassword()))
                .role(Role.WAITER)
                .build();
        return userRepository.save(user);
    }


    public User authenticate(LoginUserDto loginUser){
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    loginUser.getUsername(),
                    loginUser.getPassword()
            ));

        return userRepository.findByUsername(loginUser.getUsername()).orElseThrow();

    }



}
