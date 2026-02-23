package com.mindspark.user_service.service;

import com.mindspark.user_service.Entity.User;
import com.mindspark.user_service.dto.UserDTO;
import com.mindspark.user_service.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repository;

    @Override
    public User register(User user) {
        user.setRole("USER");
        return repository.save(user);
    }

    @Override
    public String login(UserDTO dto) {
        User user = repository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("role", user.getRole())
                .signWith(SignatureAlgorithm.HS256, "secretkey")
                .compact();
    }
}