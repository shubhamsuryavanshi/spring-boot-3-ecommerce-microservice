package com.order.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientTemplate {

    @Bean
    public WebClient webClient(WebClient.Builder webclientBuilder){
        return webclientBuilder.build();
    }
}