package com.Vybe.Vybe.serviceimpl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Vybe.Vybe.repository.UserRepository;
import com.Vybe.Vybe.Service.AuthService;
import com.Vybe.Vybe.Service.JwtService;
import com.Vybe.Vybe.bean.LoginRequest;
import com.Vybe.Vybe.bean.RegisterRequest;
import com.Vybe.Vybe.bean.UserRequest;
import com.Vybe.Vybe.entity.Role;
import com.Vybe.Vybe.entity.User;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public UserRequest register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        Role role = request.getRole() != null && request.getRole().equals("ROLE_ADMIN")
                ? Role.ROLE_ADMIN
                : Role.ROLE_USER;

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .phone(request.getPhone())
                .role(role)
                .build();

        User saved = userRepository.save(user);

        String token = jwtService.generateToken(
                saved.getId(),
                saved.getEmail(),
                saved.getRole().name()
        );

        return mapToAuthResponse(saved, token);
    }

    @Override
    public UserRequest login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(
                user.getId(),
                user.getEmail(),
                user.getRole().name()
        );

        return mapToAuthResponse(user, token);
    }

    private UserRequest mapToAuthResponse(User user, String token) {
        return UserRequest.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .phone(user.getPhone())
                .profilePicture(user.getProfilePicture())
                .token(token)
                .role(user.getRole())
                .build();
    }
}