package com.luizalebs.comunicacao_api.infraestructure.client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.domain.AbstractAuditable_;

@Configuration
public class FeignConfig {
    @Bean
    public FeignError feignError(){
        return new FeignError();
    }
}
