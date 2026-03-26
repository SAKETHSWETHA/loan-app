package com.loan.app.domain.dto.response;
import java.math.BigDecimal;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Offer {
	private BigDecimal interestRate;
	private int tenureMonths;
	private BigDecimal emi;
	private BigDecimal totalPayable;
}
