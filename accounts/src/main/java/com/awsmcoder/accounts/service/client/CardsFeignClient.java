package com.awsmcoder.accounts.service.client;

import com.awsmcoder.accounts.dto.CardsDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="cards",fallback = CardsFallback.class)
public interface CardsFeignClient {

    @GetMapping(value="/api/fetch",consumes = "application/json")
    public ResponseEntity<CardsDto> fetchCardsDetails(@RequestParam String mobileNumber);
}
