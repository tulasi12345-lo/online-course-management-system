
package com.ocms.online_course_management;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody Map<String, String> request) {

        try {
            String email = request.get("email");
            String password = request.get("password");
            String role = request.get("role");

            if (email == null || email.isBlank()
                    || password == null || password.isBlank()
                    || role == null || role.isBlank()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message",
                                "Email, password and role are required"));
            }

            if (!role.equalsIgnoreCase("STUDENT")
                    && !role.equalsIgnoreCase("INSTRUCTOR")) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message",
                                "Only STUDENT and INSTRUCTOR registration is allowed"));
            }

            UserAccount user =
                    authService.register(email, password, role);

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    Map.of(
                            "id", user.getId(),
                            "email", user.getEmail(),
                            "role", user.getRole(),
                            "message", "User registered successfully"
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }
}
