package com.awsmcoder.accounts.functions;

import com.awsmcoder.accounts.service.IAccountService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;
import java.util.logging.Logger;

@Configuration
public class AccountsFunctions {

    private static final Logger LOGGER = Logger.getLogger(AccountsFunctions.class.getName());

    @Bean
    public Consumer<Long> updateCommunication(IAccountService accountService){
        return accountNo->{
            Logger.getLogger(AccountsFunctions.class.getName()).info("Updating Communication for account number :"+accountNo);
            accountService.updateCommunicationStatus(accountNo);

        };
    }
}
