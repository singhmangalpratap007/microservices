package com.awsmcoder.accounts.service.client;

import com.awsmcoder.accounts.dto.CardsDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class CardsFallback implements CardsFeignClient{

    @Override
    public ResponseEntity<CardsDto> fetchCardsDetails(String mobileNumber) {
        return null;
    }
}
