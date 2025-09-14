package com.bluepal.service;

import com.bluepal.entity.Voters;
import com.bluepal.repository.VotersRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service // important: registers a UserDetailsService bean
public class VoterUserDetailsService implements UserDetailsService {

	@Autowired
	private  VotersRepository votersRepository;

    public VoterUserDetailsService(VotersRepository votersRepository) {
        this.votersRepository = votersRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Voters voter = votersRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));

        String authority = "ROLE_" + (voter.getRole() != null ? voter.getRole().name() : "USER");

        return User.withUsername(voter.getEmail())
                   .password(voter.getPassword())
                   .authorities(authority)
                   .accountExpired(false)
                   .accountLocked(false)
                   .credentialsExpired(false)
                   .disabled(false)
                   .build();
    }
}