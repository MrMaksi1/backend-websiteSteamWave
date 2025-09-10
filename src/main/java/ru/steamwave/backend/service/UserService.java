package ru.steamwave.backend.service;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import ru.steamwave.backend.model.User;
import ru.steamwave.backend.repository.UserRepository;
import ru.steamwave.backend.util.jwt.jwtUtil;

import java.util.Map;
import java.util.Optional;

@Transactional
@Service
public class UserService {



    private final UserRepository userRepository;
    private final jwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;


    public UserService(UserRepository userRepository, jwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }
    public String hashPassword(String password) {
        return passwordEncoder.encode(password);
    }
    public boolean checkPassword(String hashedPassword, String rawPassword) {
        return passwordEncoder.matches(rawPassword, hashedPassword);
    }

    public String register(String username, String password) throws Exception {
        Optional<User> existingUser = userRepository.findByUsername(username);
        if (existingUser.isPresent()) {
            throw new Exception("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(hashPassword(password));
        userRepository.save(user);

        return "User registered successfully";
    }

    public Map<String, String> login(String username, String password) throws Exception {
        User user = userRepository.findByUsername(username) .orElseThrow(() -> new RuntimeException("User not found"));
        if(!checkPassword(user.getPassword(), password)){throw new Exception("Wrong password");}

        String accesToken = jwtUtil.generateAccessToken(user);
        String refreshToken = jwtUtil.generateRefreshToken(user);

        return Map.of("accessToken", accesToken, "refreshToken", refreshToken);
    }

    public Map <String, String> refreshToken(Map<String, String> request) throws Exception {
        String refreshToken = request.get("refresh_token");

        if (refreshToken == null || !jwtUtil.validateToken(refreshToken))
        { throw new Exception("Invalid refresh token");}
        String username = jwtUtil.extractUsername(refreshToken);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        String accessToken = jwtUtil.generateAccessToken(user);

        return Map.of(
                "accessToken", accessToken
        );
    }
}
