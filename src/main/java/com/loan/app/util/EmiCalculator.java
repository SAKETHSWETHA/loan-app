package com.loan.app.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class EmiCalculator {

	public static BigDecimal calculate(BigDecimal principal, BigDecimal annualRate, int months) {

		BigDecimal monthlyRate = annualRate.divide(BigDecimal.valueOf(1200), 10, RoundingMode.HALF_UP);

		BigDecimal onePlusRPowerN = (BigDecimal.ONE.add(monthlyRate)).pow(months);

		BigDecimal numerator = principal.multiply(monthlyRate).multiply(onePlusRPowerN);

		BigDecimal denominator = onePlusRPowerN.subtract(BigDecimal.ONE);

		return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
	}
}
