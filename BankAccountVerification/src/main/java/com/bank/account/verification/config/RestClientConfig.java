package com.bank.account.verification.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration class for REST client settings
 */
@Configuration
public class RestClientConfig {
    
    @Value("${credit.service.timeout:30000}")
    private int creditTimeout;
    
    @Value("${kyc.service.timeout:45000}")
    private int kycTimeout;
    
    @Value("${fraud.service.timeout:40000}")
    private int fraudTimeout;
    
    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setRequestFactory(clientHttpRequestFactory());
        return restTemplate;
    }
    
    @Bean
    public ClientHttpRequestFactory clientHttpRequestFactory() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(10000); // 10 seconds connection timeout
        factory.setReadTimeout(60000);    // 60 seconds read timeout
        return factory;
    }
}
