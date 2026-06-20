package org.jsr.mvc.taskmanagementapi.service;

import org.jsr.mvc.taskmanagementapi.dto.LoginRequestDto;
import org.jsr.mvc.taskmanagementapi.dto.LoginResponseDto;
import org.jsr.mvc.taskmanagementapi.entity.User;
import org.jsr.mvc.taskmanagementapi.repo.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto loginDto) {

        User user = userRepository.findByEmail(loginDto.email())
                .orElseThrow(() -> new RuntimeException("Неверный email или пароль"));

        if (!passwordEncoder.matches(loginDto.password(), user.getPassword())) {
            throw new RuntimeException("Неверный email или пароль");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponseDto(token);
    }
}
