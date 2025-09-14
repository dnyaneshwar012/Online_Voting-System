package com.bluepal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bluepal.entity.Vote;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long>{
	 @Query("SELECT v.candidate.id, COUNT(v) FROM Vote v GROUP BY v.candidate.id ORDER BY COUNT(v) DESC")
//	    List<Object[]> getVoteResults();
//	    
	    List<Object[]> countVotesByCandidate();
//	    boolean existsByVoters_Id(Long voterId);   // Check by voters.id
//	    Optional<Vote> findByVoters_Id(Long voterId); // Fetch by voters.id
	    
//	    @Query("SELECT v.candidate.id, COUNT(v) FROM Vote v GROUP BY v.candidate.id")
//	    List<Object[]> countVotesByCandidate();
	    
	    Optional<Vote> findByVoters_Id(String voterId);


}
