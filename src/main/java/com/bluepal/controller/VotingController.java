package com.bluepal.controller;

import java.util.List;
import java.util.Map;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bluepal.dto.VoteDTO;
import com.bluepal.dto.VotingStatusResponse;
import com.bluepal.entity.Vote;
import com.bluepal.entity.Voters;
import com.bluepal.service.VoteService;
import com.bluepal.service.VotersService;

//import io.jsonwebtoken.Jwt;

@RestController
@RequestMapping("/api/voting")
@CrossOrigin(origins = "http://localhost:3000")
public class VotingController {
	@Autowired
	private VotersService votersService;
	@Autowired
	private VoteService voteService;

	private static Logger logger = LoggerFactory.getLogger(VotingController.class);

	public VotingController(VoteService voteService) {
		this.voteService = voteService;
	}

	@PostMapping("/register")
	public ResponseEntity<Voters> registerVoter(@RequestBody Voters voter) {
		logger.info("here passing the parameter:" + voter);
		return ResponseEntity.ok(votersService.registerVoter(voter));
	}

	@PostMapping("/vote")
	public ResponseEntity<Vote> castVote(@RequestBody VoteDTO voteDTO) {
		return ResponseEntity.ok(voteService.castVote(voteDTO.getVoterId(), voteDTO.getCandidateId()));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/results")
	public ResponseEntity<Map<Long, Long>> getResults() {
		logger.debug("Admin requesting vote results");
		try {
			return ResponseEntity.ok(voteService.countVotes());
		} catch (Exception e) {
			logger.error("Failed to fetch results: {}", e.getMessage());
			throw e;
		}
	}

	@GetMapping("/status/{voterId}")
	public ResponseEntity<VotingStatusResponse> getVotingStatus(@PathVariable String voterId) {
		System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
		logger.info("Fetching voting status for voterId: {}", voterId);
		return ResponseEntity.ok(voteService.getVotingStatus(voterId));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public ResponseEntity<List<Vote>> getAllVotes() {
		logger.debug("Admin requesting all votes");
		try {
			return ResponseEntity.ok(voteService.getAllVotes());
		} catch (Exception e) {
			logger.error("Failed to fetch votes: {}", e.getMessage());
			throw e;
		}
	}
}