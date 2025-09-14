package com.bluepal.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bluepal.entity.Candidate;
import com.bluepal.repository.CandidateRepository;
import com.bluepal.repository.FamilyMemberRepository;

import lombok.extern.slf4j.Slf4j;


@Service
@Slf4j
public class CandidateService {
	 @Autowired
	    private CandidateRepository candidateRepository;
	 private static Logger logger=LoggerFactory.getLogger(CandidateService.class);

//	    public Candidate addCandidate(Candidate candidate) {
//	        logger.debug("Attempting to add candidate: {}", candidate.getName());
//	        if (candidate.getName() == null || candidate.getName().trim().isEmpty()) {
//	            logger.error("Candidate name cannot be empty");
//	            throw new IllegalArgumentException("Candidate name cannot be empty");
//	        }
//	        Candidate savedCandidate = candidateRepository.save(candidate);
//	        logger.info("Candidate added successfully: {}", savedCandidate.getName());
//	        return savedCandidate;
//	    }

	 
	 
	 private FamilyMemberRepository familyMemberRepository;

	    @Transactional
	    public Candidate addCandidate(Candidate candidate) {
	        log.debug("Adding candidate: {}", candidate.getName());

	        // Ensure family members are linked back to candidate
	        if (candidate.getFamilyMembers() != null) {
	            candidate.getFamilyMembers().forEach(fm -> fm.setCandidate(candidate));
	        }

	        Candidate savedCandidate = candidateRepository.save(candidate);

	        log.info("Candidate saved with ID: {}", savedCandidate.getId());
	        return savedCandidate;
	    }
	    public List<Candidate> getAllCandidates() {
	        return candidateRepository.findAll();
	    }

	}


