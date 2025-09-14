package com.bluepal.controller;

import java.net.URI;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bluepal.dto.CandidateCreateDTO;
import com.bluepal.entity.Candidate;
import com.bluepal.repository.CandidateRepository;
import com.bluepal.service.CandidateService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/admin/candidates")
@CrossOrigin(origins = "http://localhost:3000")
@Slf4j
public class CandidateController {

	@Autowired
	private CandidateRepository candidateRepository;
	private static Logger logger = LoggerFactory.getLogger(CandidateController.class);
//
//	@Autowired
//	private CandidateService candidateService;
//
//	@PostMapping
//	@PreAuthorize("hasRole('ADMIN')")
//	public ResponseEntity<Candidate> addCandidate(@RequestBody Candidate candidate) {
//		logger.debug("Processing request to add candidate: {}", candidate.getName());
//		try {
//			Candidate savedCandidate = candidateService.addCandidate(candidate);
//			return ResponseEntity.ok(savedCandidate);
//		} catch (Exception e) {
//			logger.error("Failed to add candidate: {}", e.getMessage());
//			throw e;
//		}
//	}
	/***
	 * vote family tree.
	 */
	@Autowired
	private CandidateService candidateService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Candidate> addCandidate(@RequestBody Candidate candidate) {
        log.debug("Processing request to add candidate: {}", candidate.getName());
        try {
            Candidate savedCandidate = candidateService.addCandidate(candidate);
            return ResponseEntity.ok(savedCandidate);
        } catch (Exception e) {
            log.error("Failed to add candidate: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
	
	

//	@GetMapping
//	// @PreAuthorize("hasAnyRole('ADMIN','USER')")
//	@PreAuthorize("hasAuthority('ADMIN') or hasAuthority('USER')")
//	public ResponseEntity<List<Candidate>> getAllCandidates() {
//		logger.debug("Fetching all candidates");
//		try {
//			List<Candidate> candidates = candidateService.getAllCandidates();
//			return ResponseEntity.ok(candidates);
//		} catch (Exception e) {
//			logger.error("Failed to fetch candidates: {}", e.getMessage());
//			throw e;
//		}
//	}
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")  // only Admin can view candidates
    public ResponseEntity<List<Candidate>> getAllCandidates() {
        log.debug("Fetching all candidates");
        try {
            List<Candidate> candidates = candidateService.getAllCandidates();
            return ResponseEntity.ok(candidates);
        } catch (Exception e) {
            log.error("Failed to fetch candidates: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}