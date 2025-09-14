// src/main/java/com/bluepal/dto/VotingStatusResponse.java
package com.bluepal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VotingStatusResponse {
    private boolean hasVoted;
    private String candidate; // candidate name (optional)
}
