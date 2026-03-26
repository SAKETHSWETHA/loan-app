package com.loan.app.domain.dto.request;

import java.math.BigDecimal;

import com.loan.app.domain.enums.LoanPurpose;

import lombok.Data;

@Data
public class Loan {
	private BigDecimal amount;
	private int tenureMonths;
	private LoanPurpose purpose;

}
