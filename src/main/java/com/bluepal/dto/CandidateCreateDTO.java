package com.bluepal.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CandidateCreateDTO {
    @NotBlank
    private String name;
    private String party;
    private String description;
}