package com.loan.app.repository;
import java.util.*;
import java.util.UUID;
import com.loan.app.domain.dto.response.LoanApplicationResponse;

import org.springframework.stereotype.Repository;
@Repository

public class LoanApplicationRepository {
	 private final Map<UUID, LoanApplicationResponse> db = new HashMap<>();

	    public void save(UUID id, LoanApplicationResponse response) {
	        db.put(id, response);
	    }
}
