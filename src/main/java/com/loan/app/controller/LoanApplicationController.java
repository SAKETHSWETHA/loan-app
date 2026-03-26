package com.loan.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loan.app.domain.dto.request.LoanApplicationRequest;
import com.loan.app.domain.dto.response.LoanApplicationResponse;
import com.loan.app.service.LoanApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/applications")
@RequiredArgsConstructor
public class LoanApplicationController {

    private final LoanApplicationService service;

    @PostMapping
    public ResponseEntity<LoanApplicationResponse> createApplication(
            @RequestBody LoanApplicationRequest request) {

        LoanApplicationResponse response = service.processApplication(request);
        return ResponseEntity.ok(response);
    }
}
