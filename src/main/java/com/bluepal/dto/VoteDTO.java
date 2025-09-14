package com.bluepal.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteDTO {
	private String voterId;
	@NotNull
	private Long candidateId;

}
