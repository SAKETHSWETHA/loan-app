package com.loan.app.service;

import com.loan.app.domain.dto.request.LoanApplicationRequest;
import com.loan.app.domain.dto.response.LoanApplicationResponse;

public interface LoanApplicationService {
    LoanApplicationResponse processApplication(LoanApplicationRequest request);
}
