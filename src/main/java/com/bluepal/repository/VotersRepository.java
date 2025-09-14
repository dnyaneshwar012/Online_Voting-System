package com.bluepal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bluepal.entity.Voters;

@Repository
public interface VotersRepository  extends JpaRepository<Voters, String>{
	 Optional<Voters> findByEmail(String email);
	 boolean existsByEmail(String email);

}
