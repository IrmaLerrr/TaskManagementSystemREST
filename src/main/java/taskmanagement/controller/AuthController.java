package taskmanagement.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import taskmanagement.model.AppUser;
import taskmanagement.repository.AppUserRepository;

import java.util.Map;

@RestController
public class AuthController {
    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepository repository,
                          PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping(path = "api/accounts")
    public ResponseEntity<?> register(@Valid @RequestBody RegistrationRequest request) {
        String email = request.email().toLowerCase();
        if (repository.existsByUsername(email))
            return ResponseEntity.status(409).body(Map.of("error", "Email already exists"));

        var user = new AppUser();
        user.setUsername(email);
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setAuthority("ROLE_USER");

        repository.save(user);

        return ResponseEntity.ok().build();
    }

    @GetMapping(path = "api/tasks")
    public ResponseEntity<?> getTask() {
        return ResponseEntity.ok().build();
    }

    public record RegistrationRequest(
            @NotBlank(message = "Email is required")
            @Pattern(
                    regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$",
                    message = "Invalid email format"
            )
            String email,
            @NotBlank(message = "Password is required")
            @Size(min = 6, message = "Password must be at least 6 characters")
            String password
    ) {
    }
}
