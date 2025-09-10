package ru.steamwave.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.steamwave.backend.service.UserService;
import ru.steamwave.backend.util.dto.UserDto;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody UserDto userDto) {
        try {
            String result = userService.register(userDto.getUsername(), userDto.getPassword());
            return ResponseEntity.ok(Map.of("message", result)); // ✅ JSON
        } catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of("message", e.getMessage())); // ✅ JSON
        }
    }
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody UserDto userDto) {
        try {
            // вызываем сервис, который возвращает ResponseEntity<Map<String,String>>
            return ResponseEntity.ok(userService.login(userDto.getUsername(), userDto.getPassword()));
        } catch (Exception e) {
            // если ошибка — возвращаем JSON с сообщением
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refresh(@RequestBody Map<String, String> request) {

        try {
            return ResponseEntity.ok(userService.refreshToken(request));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", e.getMessage()));
        }
    }
    

}
