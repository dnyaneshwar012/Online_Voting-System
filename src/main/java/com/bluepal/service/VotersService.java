package com.bluepal.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bluepal.entity.Voters;
import com.bluepal.repository.VotersRepository;

@Service
public class VotersService {
	@Autowired
	private VotersRepository voterRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;

	public Voters registerVoter(Voters voter) {
		if (voterRepository.existsByEmail(voter.getEmail())) {
			throw new IllegalArgumentException("Email already registered");
		}
		voter.setId("V" + UUID.randomUUID().toString().substring(0, 8));
		return voterRepository.save(voter);
	}
}
