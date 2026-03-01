package com.awsmcoder.accounts.service.client;

import com.awsmcoder.accounts.dto.LoansDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class LoansFallback implements LoansFeignClient{


    @Override
    public ResponseEntity<LoansDto> fetchLoansDetails(String mobileNumber) {
        return null;
    }
}
