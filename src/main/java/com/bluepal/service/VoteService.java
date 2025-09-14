package com.bluepal.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.bluepal.dto.VotingStatusResponse;
import com.bluepal.entity.Candidate;
import com.bluepal.entity.Vote;
import com.bluepal.entity.Voters;
import com.bluepal.repository.CandidateRepository;
import com.bluepal.repository.VoteRepository;
import com.bluepal.repository.VotersRepository;

import jakarta.transaction.Transactional;

@Service
public class VoteService {

	@Autowired
	private VoteRepository voteRepository;
	@Autowired
	private VotersRepository voterRepository;
	@Autowired
	private CandidateRepository candidateRepository;
	private final Logger logger = LoggerFactory.getLogger(VoteService.class);


	public Vote castVote(String voterId, Long candidateId) {
		Voters voter = voterRepository.findById(voterId)
				.orElseThrow(() -> new IllegalArgumentException("Voter not found"));
		Candidate candidate = candidateRepository.findById(candidateId)
				.orElseThrow(() -> new IllegalArgumentException("Candidate not found"));

		if (voter.isHasVoted()) {
			throw new IllegalStateException("Voter has already voted");
		}

		Vote vote = new Vote();
		vote.setVoters(voter);
		vote.setCandidate(candidate);
		voter.setHasVoted(true);

		voterRepository.save(voter);
		return voteRepository.save(vote);
	}

	public Map<Long, Long> countVotes() {
		logger.debug("Counting votes for all candidates");
		List<Object[]> voteCounts = voteRepository.countVotesByCandidate();
		Map<Long, Long> result = new HashMap<>();
		for (Object[] count : voteCounts) {
			Long candidateId = ((Number) count[0]).longValue();
			Long voteCount = ((Number) count[1]).longValue();
			result.put(candidateId, voteCount);
		}
		logger.info("Retrieved vote counts for {} candidates", result.size());
		return result;
	}

	public List<Vote> getAllVotes() {
		logger.debug("Fetching all votes");
		List<Vote> votes = voteRepository.findAll();
		logger.info("Retrieved {} votes", votes.size());
		return votes;
	}
	
	public VotingStatusResponse getVotingStatus(String voterId) {
	    Voters voter = voterRepository.findById(voterId)
	            .orElseThrow(() -> new IllegalArgumentException("Voter not found"));

	    if (!voter.isHasVoted()) {
	        return new VotingStatusResponse(false, null);
	    }

	    Vote vote = voteRepository.findByVoters_Id(voterId).orElse(null);
	    String candidateName = (vote != null) ? vote.getCandidate().getName() : null;

	    return new VotingStatusResponse(true, candidateName);
	}

	

}

