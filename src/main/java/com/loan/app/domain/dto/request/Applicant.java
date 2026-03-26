package com.loan.app.domain.dto.request;

import java.math.BigDecimal;

import com.loan.app.domain.enums.EmploymentType;

import lombok.Data;

@Data
public class Applicant {
	private String name;
	private int age;
	private BigDecimal monthlyIncome;
	private EmploymentType employmentType;
	private int creditScore;
}
