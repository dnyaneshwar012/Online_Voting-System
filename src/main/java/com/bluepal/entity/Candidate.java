package com.bluepal.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "candidates")
@Data
public class Candidate {

	
//	@OneToMany(mappedBy = "candidate")
//	@JsonIgnore
//	private List<Vote> votes; 
//	 @Id
//	    @GeneratedValue(strategy = GenerationType.IDENTITY)
//	    private Long id;
//	    private String name;
//
//	    public Long getId() {
//	        return id;
//	    }
//
//	    public void setId(Long id) {
//	        this.id = id;
//	    }
//
//	    public String getName() {
//	        return name;
//	    }
//
//	    public void setName(String name) {
//	        this.name = name;
//	    }
//	   
	    /*
	     * 
	     */
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    // Candidate basic info
	    private String name;

	    private String position; // e.g., Prime Minister, Chief Minister, etc.

	    private String partySymbol; // could be a path or string identifier

	    private String imageUrl; // store image URL or base64 string

	    // One candidate can have multiple family members
	    @OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL, orphanRemoval = true)
	    @JsonManagedReference 
	    private List<FamilyMember> familyMembers;
	    
}
