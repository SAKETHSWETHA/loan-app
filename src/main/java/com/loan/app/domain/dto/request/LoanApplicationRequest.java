package com.loan.app.domain.dto.request;

import lombok.Data;

@Data
public class LoanApplicationRequest {
	  private Applicant applicant;
	    private Loan loan;
}
