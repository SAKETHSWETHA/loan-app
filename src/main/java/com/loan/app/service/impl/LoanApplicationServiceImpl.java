package com.loan.app.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.loan.app.domain.dto.request.Applicant;
import com.loan.app.domain.dto.request.Loan;
import com.loan.app.domain.dto.request.LoanApplicationRequest;
import com.loan.app.domain.dto.response.LoanApplicationResponse;
import com.loan.app.domain.dto.response.Offer;
import com.loan.app.domain.enums.ApplicationStatus;
import com.loan.app.domain.enums.RiskBand;
import com.loan.app.domain.enums.EmploymentType;
import com.loan.app.exception.BadRequestException;
import com.loan.app.repository.LoanApplicationRepository;
import com.loan.app.service.LoanApplicationService;
import com.loan.app.util.EmiCalculator;


@Service
public class LoanApplicationServiceImpl implements LoanApplicationService {

    private final LoanApplicationRepository repository;

    public LoanApplicationServiceImpl(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    @Override
    public LoanApplicationResponse processApplication(LoanApplicationRequest request) {

        validate(request);

        UUID appId = UUID.randomUUID();
        List<String> rejectionReasons = new ArrayList<>();

        RiskBand riskBand = classifyRisk(request.getApplicant().getCreditScore());

        BigDecimal interestRate = calculateInterest(request, riskBand);

        BigDecimal emi = EmiCalculator.calculate(
                request.getLoan().getAmount(),
                interestRate,
                request.getLoan().getTenureMonths()
        );

        if (request.getApplicant().getCreditScore() < 600) {
            rejectionReasons.add("LOW_CREDIT_SCORE");
        }

        int age = request.getApplicant().getAge();
        int tenureYears = request.getLoan().getTenureMonths() / 12;

        if (age + tenureYears > 65) {
            rejectionReasons.add("AGE_TENURE_LIMIT_EXCEEDED");
        }

        BigDecimal income = request.getApplicant().getMonthlyIncome();

        if (emi.compareTo(income.multiply(BigDecimal.valueOf(0.6))) > 0) {
            rejectionReasons.add("EMI_EXCEEDS_60_PERCENT");
        }

        if (!rejectionReasons.isEmpty()) {
            return LoanApplicationResponse.builder()
                    .applicationId(appId)
                    .status(ApplicationStatus.REJECTED)
                    .rejectionReasons(rejectionReasons)
                    .build();
        }

        if (emi.compareTo(income.multiply(BigDecimal.valueOf(0.5))) > 0) {
            return LoanApplicationResponse.builder()
                    .applicationId(appId)
                    .status(ApplicationStatus.REJECTED)
                    .rejectionReasons(List.of("EMI_EXCEEDS_50_PERCENT"))
                    .build();
        }

        BigDecimal totalPayable = emi.multiply(BigDecimal.valueOf(request.getLoan().getTenureMonths()));

        Offer offer = Offer.builder()
                .interestRate(interestRate)
                .tenureMonths(request.getLoan().getTenureMonths())
                .emi(emi)
                .totalPayable(totalPayable)
                .build();

        return LoanApplicationResponse.builder()
                .applicationId(appId)
                .status(ApplicationStatus.APPROVED)
                .riskBand(riskBand)
                .offer(offer)
                .build();
    }

    private void validate(LoanApplicationRequest request) {

        Applicant a = request.getApplicant();
        Loan l = request.getLoan();

        if (a.getAge() < 21 || a.getAge() > 60)
            throw new BadRequestException("Invalid age");

        if (a.getCreditScore() < 300 || a.getCreditScore() > 900)
            throw new BadRequestException("Invalid credit score");

        if (l.getAmount().compareTo(BigDecimal.valueOf(10000)) < 0 ||
            l.getAmount().compareTo(BigDecimal.valueOf(5000000)) > 0)
            throw new BadRequestException("Invalid loan amount");

        if (l.getTenureMonths() < 6 || l.getTenureMonths() > 360)
            throw new BadRequestException("Invalid tenure");

        if (a.getMonthlyIncome().compareTo(BigDecimal.ZERO) <= 0)
            throw new BadRequestException("Income must be positive");
    }

    private RiskBand classifyRisk(int score) {
        if (score >= 750) return RiskBand.LOW;
        if (score >= 650) return RiskBand.MEDIUM;
        return RiskBand.HIGH;
    }

    private BigDecimal calculateInterest(LoanApplicationRequest req, RiskBand band) {

        BigDecimal rate = BigDecimal.valueOf(12);

        switch (band) {
            case MEDIUM -> rate = rate.add(BigDecimal.valueOf(1.5));
            case HIGH -> rate = rate.add(BigDecimal.valueOf(3));
            default -> {}
        }

        if (req.getApplicant().getEmploymentType() == EmploymentType.SELF_EMPLOYED) {
            rate = rate.add(BigDecimal.ONE);
        }

        if (req.getLoan().getAmount().compareTo(BigDecimal.valueOf(1000000)) > 0) {
            rate = rate.add(BigDecimal.valueOf(0.5));
        }

        return rate;
    }
}