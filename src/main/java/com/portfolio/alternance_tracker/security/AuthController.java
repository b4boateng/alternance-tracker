package com.portfolio.alternance_tracker.security;

import com.portfolio.alternance_tracker.exception.ResourceAlreadyExistsException;
import com.portfolio.alternance_tracker.security.dto.AuthResponse;
import com.portfolio.alternance_tracker.security.dto.LoginRequest;
import com.portfolio.alternance_tracker.security.dto.RegisterRequest;
import com.portfolio.alternance_tracker.user.Role;
import com.portfolio.alternance_tracker.user.User;
import com.portfolio.alternance_tracker.user.UserRepository;
import jakarta.validation.Valid;
import org.apache.catalina.Authenticator;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthController(UserRepository userRepository, JwtService jwtService, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;

    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {

        // your turn: B. if the username exists, throw
        if (userRepository.existsByUsername(request.username())) {
            throw new ResourceAlreadyExistsException("Username already taken");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new ResourceAlreadyExistsException("Email already registered");
        }


        User user = new User(request.username(), passwordEncoder.encode(request.password()),  request.email(), Role.ROLE_USER);
        userRepository.save(user);

        return new AuthResponse(jwtService.generateToken(user.getUsername()));
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {


        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        // your turn: A. username, then password
                        request.username(), request.password()
                ));

        // your turn: B. return a token for this user
        return new AuthResponse(jwtService.generateToken(request.username()));
    }
}
