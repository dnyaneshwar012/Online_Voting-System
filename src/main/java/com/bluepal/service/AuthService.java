package com.bluepal.service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bluepal.domain.Role;
import com.bluepal.dto.LoginRequest;
import com.bluepal.dto.RegisterRequest;
import com.bluepal.entity.Voters;
import com.bluepal.repository.VotersRepository;

@Service
public class AuthService {
    @Autowired
    private VotersRepository voterRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JWTService jWTService; 
    
    private static Logger logger=LoggerFactory.getLogger(AuthService.class);

    /*
     * Register for the usesr
     */
   public Voters register(RegisterRequest req) {
    return register(req, Role.USER);
}
   
public Voters register(RegisterRequest req, Role role) {
    logger.debug("Attempting to register user with email: {}", req.getEmail());
    if (voterRepository.findByEmail(req.getEmail()).isPresent()) {
        logger.error("Email already exists: {}", req.getEmail());
        throw new RuntimeException("Email already exists");
    }

    Voters voter = new Voters();
    voter.setId("V" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
    voter.setName(req.getName());
    voter.setEmail(req.getEmail());
    String hashedPassword = passwordEncoder.encode(req.getPassword());
    System.out.println("AAAAAAAAAAAAAAAA"+hashedPassword);
    voter.setPassword(hashedPassword);
    logger.debug("Password hashed for email: {}", req.getEmail());
    voter.setMobileNo(req.getMobileNo());
    voter.setRole(role);
    voter.setHasVoted(false);
    voter.setRegisteredAt(LocalDateTime.now());
    Voters savedVoter = voterRepository.save(voter);
    logger.info("User registered successfully: {}", req.getEmail());
    return savedVoter;
}
public Map<String, Object> login(LoginRequest req) {
    logger.debug("Login attempt for email: {}", req.getEmail());
    Voters voter = voterRepository.findByEmail(req.getEmail())
            .orElseThrow(() -> {
                logger.error("User not found with email: {}", req.getEmail());
                return new RuntimeException("Invalid credentials: User not found");
            });

    if (!passwordEncoder.matches(req.getPassword(), voter.getPassword())) {
        logger.error("Invalid password for email: {}", req.getEmail());
        throw new RuntimeException("Invalid credentials: Incorrect password");
    }

    String token = jWTService.generateToken(voter);

    logger.info("Login successful for email: {}", req.getEmail());

    // Return token + user details
    return Map.of(
            "token", token,
            "user", Map.of(
                    "id", voter.getId(),
                    "name", voter.getName(),
                    "email", voter.getEmail(),
                    "role", voter.getRole().name()
            )
    );
}

}