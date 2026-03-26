package com.loan.app.domain.dto.response;

import java.util.List;
import java.util.UUID;

import com.loan.app.domain.enums.ApplicationStatus;
import com.loan.app.domain.enums.RiskBand;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoanApplicationResponse {
	private UUID applicationId;
	private ApplicationStatus status;
	private RiskBand riskBand;
	private Offer offer;
	private List<String> rejectionReasons;
}
