package com.bank.account.verification.service;

import com.bank.account.verification.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * Service class for bank account verification with external providers
 * Makes REST calls to Credit Bureau, KYC, and Fraud Check services
 */
@Service
public class AccountVerificationService {
    
    private static final Logger logger = LoggerFactory.getLogger(AccountVerificationService.class);
    
    private final RestTemplate restTemplate;
    
    @Value("${credit.service.url}")
    private String creditServiceUrl;
    
    @Value("${credit.service.timeout:30000}")
    private int creditTimeout;
    
    @Value("${kyc.service.url}")
    private String kycServiceUrl;
    
    @Value("${kyc.service.timeout:45000}")
    private int kycTimeout;
    
    @Value("${fraud.service.url}")
    private String fraudServiceUrl;
    
    @Value("${fraud.service.timeout:40000}")
    private int fraudTimeout;
    
    @Autowired
    public AccountVerificationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    /**
     * Credit Check - makes REST call to Credit Bureau API
     */
    public CreditCheckResponse performCreditCheck(AccountVerificationRequest request) {
        logger.info("Starting credit check for request: {}", request.getRequestId());
        
        try {
            // Prepare request payload
            Map<String, Object> creditRequest = new HashMap<>();
            creditRequest.put("customerId", request.getCustomerId());
            creditRequest.put("ssn", request.getSsn());
            creditRequest.put("firstName", request.getFirstName());
            creditRequest.put("lastName", request.getLastName());
            creditRequest.put("dateOfBirth", request.getDateOfBirth().format(DateTimeFormatter.ISO_LOCAL_DATE));
            creditRequest.put("address", request.getAddress());
            creditRequest.put("city", request.getCity());
            creditRequest.put("state", request.getState());
            creditRequest.put("zipCode", request.getZipCode());
            creditRequest.put("annualIncome", request.getAnnualIncome());
            creditRequest.put("employmentStatus", request.getEmploymentStatus());
            creditRequest.put("requestId", request.getRequestId());
            
            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("User-Agent", "BankAccountVerification/1.0");
            headers.set("X-Request-ID", request.getRequestId());
            headers.set("X-Service-Provider", "CreditBureau");
            
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(creditRequest, headers);
            
            // Make REST call
            ResponseEntity<CreditCheckResponse> response = restTemplate.exchange(
                creditServiceUrl + "/check",
                HttpMethod.POST,
                entity,
                CreditCheckResponse.class
            );
            
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                CreditCheckResponse creditResponse = response.getBody();
                logger.info("Credit check completed for request: {} with approval: {}", 
                           request.getRequestId(), creditResponse.isApproved());
                return creditResponse;
            } else {
                throw new RuntimeException("Credit service returned unexpected response: " + response.getStatusCode());
            }
            
        } catch (HttpClientErrorException e) {
            logger.error("Credit check client error for request: {} - Status: {}, Body: {}", 
                        request.getRequestId(), e.getStatusCode(), e.getResponseBodyAsString(), e);
            
            CreditCheckResponse errorResponse = new CreditCheckResponse();
            errorResponse.setApproved(false);
            errorResponse.setResponseCode("CREDIT_CLIENT_ERROR");
            errorResponse.setResponseMessage("Credit check client error: " + e.getStatusCode());
            return errorResponse;
            
        } catch (HttpServerErrorException e) {
            logger.error("Credit check server error for request: {} - Status: {}, Body: {}", 
                        request.getRequestId(), e.getStatusCode(), e.getResponseBodyAsString(), e);
            
            CreditCheckResponse errorResponse = new CreditCheckResponse();
            errorResponse.setApproved(false);
            errorResponse.setResponseCode("CREDIT_SERVER_ERROR");
            errorResponse.setResponseMessage("Credit check server error: " + e.getStatusCode());
            return errorResponse;
            
        } catch (ResourceAccessException e) {
            logger.error("Credit check timeout/connection error for request: {}", request.getRequestId(), e);
            
            CreditCheckResponse errorResponse = new CreditCheckResponse();
            errorResponse.setApproved(false);
            errorResponse.setResponseCode("CREDIT_TIMEOUT");
            errorResponse.setResponseMessage("Credit check service timeout or connection error");
            return errorResponse;
            
        } catch (Exception e) {
            logger.error("Credit check failed for request: {}", request.getRequestId(), e);
            
            CreditCheckResponse errorResponse = new CreditCheckResponse();
            errorResponse.setApproved(false);
            errorResponse.setResponseCode("CREDIT_ERROR");
            errorResponse.setResponseMessage("Credit check failed: " + e.getMessage());
            return errorResponse;
        }
    }
    
    /**
     * KYC Verification - makes REST call to KYC service API
     */
    public KYCResponse performKYCVerification(AccountVerificationRequest request) {
        logger.info("Starting KYC verification for request: {}", request.getRequestId());
        
        try {
            // Prepare request payload
            Map<String, Object> kycRequest = new HashMap<>();
            kycRequest.put("customerId", request.getCustomerId());
            kycRequest.put("ssn", request.getSsn());
            kycRequest.put("firstName", request.getFirstName());
            kycRequest.put("lastName", request.getLastName());
            kycRequest.put("dateOfBirth", request.getDateOfBirth().format(DateTimeFormatter.ISO_LOCAL_DATE));
            kycRequest.put("email", request.getEmail());
            kycRequest.put("phoneNumber", request.getPhoneNumber());
            kycRequest.put("address", request.getAddress());
            kycRequest.put("city", request.getCity());
            kycRequest.put("state", request.getState());
            kycRequest.put("zipCode", request.getZipCode());
            kycRequest.put("requestId", request.getRequestId());
            
            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("User-Agent", "BankAccountVerification/1.0");
            headers.set("X-Request-ID", request.getRequestId());
            headers.set("X-Service-Provider", "KYC");
            
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(kycRequest, headers);
            
            // Make REST call
            ResponseEntity<KYCResponse> response = restTemplate.exchange(
                kycServiceUrl + "/verify",
                HttpMethod.POST,
                entity,
                KYCResponse.class
            );
            
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                KYCResponse kycResponse = response.getBody();
                logger.info("KYC verification completed for request: {} with verification: {}", 
                           request.getRequestId(), kycResponse.isVerified());
                return kycResponse;
            } else {
                throw new RuntimeException("KYC service returned unexpected response: " + response.getStatusCode());
            }
            
        } catch (HttpClientErrorException e) {
            logger.error("KYC verification client error for request: {} - Status: {}, Body: {}", 
                        request.getRequestId(), e.getStatusCode(), e.getResponseBodyAsString(), e);
            
            KYCResponse errorResponse = new KYCResponse();
            errorResponse.setVerified(false);
            errorResponse.setResponseCode("KYC_CLIENT_ERROR");
            errorResponse.setResponseMessage("KYC verification client error: " + e.getStatusCode());
            return errorResponse;
            
        } catch (HttpServerErrorException e) {
            logger.error("KYC verification server error for request: {} - Status: {}, Body: {}", 
                        request.getRequestId(), e.getStatusCode(), e.getResponseBodyAsString(), e);
            
            KYCResponse errorResponse = new KYCResponse();
            errorResponse.setVerified(false);
            errorResponse.setResponseCode("KYC_SERVER_ERROR");
            errorResponse.setResponseMessage("KYC verification server error: " + e.getStatusCode());
            return errorResponse;
            
        } catch (ResourceAccessException e) {
            logger.error("KYC verification timeout/connection error for request: {}", request.getRequestId(), e);
            
            KYCResponse errorResponse = new KYCResponse();
            errorResponse.setVerified(false);
            errorResponse.setResponseCode("KYC_TIMEOUT");
            errorResponse.setResponseMessage("KYC verification service timeout or connection error");
            return errorResponse;
            
        } catch (Exception e) {
            logger.error("KYC verification failed for request: {}", request.getRequestId(), e);
            
            KYCResponse errorResponse = new KYCResponse();
            errorResponse.setVerified(false);
            errorResponse.setResponseCode("KYC_ERROR");
            errorResponse.setResponseMessage("KYC verification failed: " + e.getMessage());
            return errorResponse;
        }
    }
    
    /**
     * Fraud Check - makes REST call to Fraud Detection service API
     */
    public FraudCheckResponse performFraudCheck(AccountVerificationRequest request) {
        logger.info("Starting fraud check for request: {}", request.getRequestId());
        
        try {
            // Prepare request payload
            Map<String, Object> fraudRequest = new HashMap<>();
            fraudRequest.put("customerId", request.getCustomerId());
            fraudRequest.put("ssn", request.getSsn());
            fraudRequest.put("firstName", request.getFirstName());
            fraudRequest.put("lastName", request.getLastName());
            fraudRequest.put("dateOfBirth", request.getDateOfBirth().format(DateTimeFormatter.ISO_LOCAL_DATE));
            fraudRequest.put("email", request.getEmail());
            fraudRequest.put("phoneNumber", request.getPhoneNumber());
            fraudRequest.put("address", request.getAddress());
            fraudRequest.put("city", request.getCity());
            fraudRequest.put("state", request.getState());
            fraudRequest.put("zipCode", request.getZipCode());
            fraudRequest.put("requestId", request.getRequestId());
            
            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("User-Agent", "BankAccountVerification/1.0");
            headers.set("X-Request-ID", request.getRequestId());
            headers.set("X-Service-Provider", "FraudDetection");
            
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(fraudRequest, headers);
            
            // Make REST call
            ResponseEntity<FraudCheckResponse> response = restTemplate.exchange(
                fraudServiceUrl + "/check",
                HttpMethod.POST,
                entity,
                FraudCheckResponse.class
            );
            
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                FraudCheckResponse fraudResponse = response.getBody();
                logger.info("Fraud check completed for request: {} with clean status: {}", 
                           request.getRequestId(), fraudResponse.isClean());
                return fraudResponse;
            } else {
                throw new RuntimeException("Fraud service returned unexpected response: " + response.getStatusCode());
            }
            
        } catch (HttpClientErrorException e) {
            logger.error("Fraud check client error for request: {} - Status: {}, Body: {}", 
                        request.getRequestId(), e.getStatusCode(), e.getResponseBodyAsString(), e);
            
            FraudCheckResponse errorResponse = new FraudCheckResponse();
            errorResponse.setClean(false);
            errorResponse.setResponseCode("FRAUD_CLIENT_ERROR");
            errorResponse.setResponseMessage("Fraud check client error: " + e.getStatusCode());
            return errorResponse;
            
        } catch (HttpServerErrorException e) {
            logger.error("Fraud check server error for request: {} - Status: {}, Body: {}", 
                        request.getRequestId(), e.getStatusCode(), e.getResponseBodyAsString(), e);
            
            FraudCheckResponse errorResponse = new FraudCheckResponse();
            errorResponse.setClean(false);
            errorResponse.setResponseCode("FRAUD_SERVER_ERROR");
            errorResponse.setResponseMessage("Fraud check server error: " + e.getStatusCode());
            return errorResponse;
            
        } catch (ResourceAccessException e) {
            logger.error("Fraud check timeout/connection error for request: {}", request.getRequestId(), e);
            
            FraudCheckResponse errorResponse = new FraudCheckResponse();
            errorResponse.setClean(false);
            errorResponse.setResponseCode("FRAUD_TIMEOUT");
            errorResponse.setResponseMessage("Fraud check service timeout or connection error");
            return errorResponse;
            
        } catch (Exception e) {
            logger.error("Fraud check failed for request: {}", request.getRequestId(), e);
            
            FraudCheckResponse errorResponse = new FraudCheckResponse();
            errorResponse.setClean(false);
            errorResponse.setResponseCode("FRAUD_ERROR");
            errorResponse.setResponseMessage("Fraud check failed: " + e.getMessage());
            return errorResponse;
        }
    }
    
    /**
     * Utility method to validate SSN format
     */
    public boolean isValidSSN(String ssn) {
        if (ssn == null || ssn.trim().isEmpty()) {
            return false;
        }
        
        // Remove any non-digit characters
        String cleanSsn = ssn.replaceAll("[^0-9]", "");
        
        // Check if it's 9 digits
        if (cleanSsn.length() != 9) {
            return false;
        }
        
        // Check for invalid SSN patterns
        String[] invalidPatterns = {
            "000000000", "111111111", "222222222", "333333333",
            "444444444", "555555555", "666666666", "777777777",
            "888888888", "999999999", "123456789", "000000001"
        };
        
        for (String pattern : invalidPatterns) {
            if (cleanSsn.equals(pattern)) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Utility method to validate date of birth
     */
    public boolean isValidDOB(LocalDate dob) {
        if (dob == null) {
            return false;
        }
        
        LocalDate today = LocalDate.now();
        LocalDate minDate = today.minusYears(120); // No one should be older than 120
        LocalDate maxDate = today.minusYears(16);  // Must be at least 16 years old
        
        return dob.isAfter(minDate) && dob.isBefore(maxDate);
    }
    
    /**
     * Utility method to validate initial deposit amount
     */
    public boolean isValidInitialDeposit(BigDecimal deposit) {
        if (deposit == null) {
            return false;
        }
        
        // Minimum deposit of $25, maximum of $1,000,000
        BigDecimal minDeposit = new BigDecimal("25.00");
        BigDecimal maxDeposit = new BigDecimal("1000000.00");
        
        return deposit.compareTo(minDeposit) >= 0 && deposit.compareTo(maxDeposit) <= 0;
    }
}
