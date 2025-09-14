package com.bluepal.controller;

import com.bluepal.domain.Role;
import com.bluepal.dto.LoginRequest;
import com.bluepal.dto.RegisterRequest;
import com.bluepal.entity.Voters;
import com.bluepal.service.AuthService;
import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

	@Autowired
    private AuthService authService;
	private static Logger logger=LoggerFactory.getLogger(AuthController.class);

	/*
	 * Login is common here both of it.
	 */
//	@PostMapping("/login")
//    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
//        logger.debug("Processing login request for email: {}", req.getEmail());
//        try {
//            return ResponseEntity.ok(authService.login(req));
//        } catch (RuntimeException e) {
//            logger.error("Login failed: {}", e.getMessage());
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", e.getMessage()));
//        }
//    }
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
	    logger.debug("Processing login request for email: {}", req.getEmail());
	    try {
	        return ResponseEntity.ok(authService.login(req));
	    } catch (RuntimeException e) {
	        logger.error("Login failed: {}", e.getMessage());
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", e.getMessage()));
	    }
	}


	/*
	 * Register for user here 
	 */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        logger.debug("Processing register request for email: {}", req.getEmail());
        try {
            Voters saved = authService.register(req);
            return ResponseEntity.status(HttpStatus.CREATED).body(
                    Map.of(
                            "id", saved.getId(),
                            "name", saved.getName(),
                            "email", saved.getEmail(),
                            "role", saved.getRole().name(),
                            "registeredAt", saved.getRegisteredAt()
                    )
            );
        } catch (RuntimeException e) {
            logger.error("Registration failed: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }

    /*
     * register for Admin here
     */
    @PostMapping("/register-admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> registerAdmin(@Valid @RequestBody RegisterRequest req) {
        logger.debug("Processing admin register request for email: {}", req.getEmail());
        try {
            Voters saved = authService.register(req, Role.ADMIN);
            return ResponseEntity.status(HttpStatus.CREATED).body(
                    Map.of(
                            "id", saved.getId(),
                            "name", saved.getName(),
                            "email", saved.getEmail(),
                            "role", saved.getRole().name(),
                            "registeredAt", saved.getRegisteredAt()
                    )
            );
        } catch (RuntimeException e) {
            logger.error("Admin registration failed: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }
}