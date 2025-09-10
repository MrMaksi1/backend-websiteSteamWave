package ru.steamwave.backend.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.steamwave.backend.service.UserService;
import ru.steamwave.backend.util.dto.UserDto;
import ru.steamwave.backend.util.jwt.jwtUtil;

import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:3000")
public class ProfileController {

    private final jwtUtil jwtUtil;

    public ProfileController(jwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }
    @GetMapping
    public ResponseEntity<Map<String, String>> getProfile(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Missing token"));
        }
        String token = authHeader.substring(7);

        if (!jwtUtil.validateToken(token)) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid or expired token"));
        }

        String username = jwtUtil.extractUsername(token);
        String role = jwtUtil.extractRole(token);

        Map<String, String> response = new java.util.HashMap<>();
        response.put("username", username != null ? username : "");
        response.put("role", role != null ? role : "");

        return ResponseEntity.ok(response);
    }
}
