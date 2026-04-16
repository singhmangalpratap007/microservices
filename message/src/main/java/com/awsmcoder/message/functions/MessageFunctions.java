package com.awsmcoder.message.functions;


import com.awsmcoder.message.dto.AccountsMsgDto;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.logging.Logger;

@Configuration
public class MessageFunctions {

    public static final Logger logger = Logger.getLogger(MessageFunctions.class.getName());


    @Bean
    public Function<AccountsMsgDto,AccountsMsgDto> email(){
      return  accountsMsgDto -> {
          logger.info("Sending emails with details :"+accountsMsgDto.toString());
          return accountsMsgDto;
      };
    }

    @Bean
    public Function<AccountsMsgDto,Long> sms(){
        return  accountsMsgDto -> {
            logger.info("Sending sms with details :"+accountsMsgDto.toString());
            return accountsMsgDto.accountNumber();
        };
    }

}
