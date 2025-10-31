
package com.example.userservice.service;

import com.example.userservice.dto.RegisterRequest;
import com.example.userservice.model.User;
import com.example.userservice.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * User service handles registration, authentication and user retrieval.
 */
@Service
public class UserService {
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    /**
     * Register a new user.
     * @param req registration request
     * @return saved user (without password in response)
     */
    public User register(RegisterRequest req) {
        if (repo.findByUsername(req.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(encoder.encode(req.getPassword()));
        u.setEmail(req.getEmail());
        return repo.save(u);
    }

    /**
     * Authenticate user and return username if valid.
     */
    public Optional<User> authenticate(String username, String rawPassword) {
        Optional<User> u = repo.findByUsername(username);
        if (u.isPresent() && encoder.matches(rawPassword, u.get().getPassword())) {
            return u;
        }
        return Optional.empty();
    }

    public Optional<User> findByUsername(String username) {
        return repo.findByUsername(username);
    }
}
