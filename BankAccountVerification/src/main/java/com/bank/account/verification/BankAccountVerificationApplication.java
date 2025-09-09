package com.bank.account.verification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
// import org.kie.kogito.spring.KogitoSpringApplication;

/**
 * Main application class for the Bank Account Verification Workflow
 * This class serves as the entry point for Spring Boot with Kogito
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.bank.account.verification")
public class BankAccountVerificationApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankAccountVerificationApplication.class, args);
    }
}
