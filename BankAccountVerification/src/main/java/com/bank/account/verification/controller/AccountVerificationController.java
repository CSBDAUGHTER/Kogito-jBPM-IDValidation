package com.bank.account.verification.controller;

import com.bank.account.verification.*;
import com.bank.account.verification.service.AccountVerificationService;
// import org.kie.kogito.process.Process;
// import org.kie.kogito.process.ProcessInstance;
// import org.kie.kogito.process.ProcessInstances;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;

/**
 * REST Controller for Bank Account Verification workflow
 */
@RestController
@RequestMapping("/api/account-verification")
public class AccountVerificationController {
    
    private static final Logger logger = LoggerFactory.getLogger(AccountVerificationController.class);
    
    @Autowired
    private AccountVerificationService verificationService;
    
    // @Autowired
    // private Process<AccountVerificationWorkflowModel> accountVerificationProcess;
    
    // Simple in-memory storage for workflow instances (temporary)
    private final Map<String, AccountVerificationWorkflowModel> workflowInstances = new ConcurrentHashMap<>();
    
    /**
     * Start account verification workflow
     */
    @PostMapping("/start")
    public ResponseEntity<Map<String, Object>> startVerification(@RequestBody AccountVerificationRequest request) {
        logger.info("Starting account verification workflow for customer: {}", request.getCustomerId());
        
        try {
            // Validate input
            if (!verificationService.isValidSSN(request.getSsn())) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("INVALID_SSN", "Invalid SSN format"));
            }
            
            if (!verificationService.isValidDOB(request.getDateOfBirth())) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("INVALID_DOB", "Invalid date of birth"));
            }
            
            if (!verificationService.isValidInitialDeposit(request.getInitialDeposit())) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("INVALID_DEPOSIT", "Invalid initial deposit amount"));
            }
            
            // Create workflow model
            AccountVerificationWorkflowModel model = new AccountVerificationWorkflowModel();
            model.setAccountRequest(request);
            
            // Generate process instance ID
            String processInstanceId = UUID.randomUUID().toString();
            
            // Store the workflow instance
            workflowInstances.put(processInstanceId, model);
            
            // Start the verification process (simplified)
            startVerificationProcess(model);
            
            Map<String, Object> response = new HashMap<>();
            response.put("processInstanceId", processInstanceId);
            response.put("requestId", request.getRequestId());
            response.put("status", "STARTED");
            response.put("message", "Account verification workflow started successfully");
            
            logger.info("Account verification workflow started with instance ID: {}", processInstanceId);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to start account verification workflow", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("WORKFLOW_START_ERROR", e.getMessage()));
        }
    }
    
    /**
     * Get workflow status
     */
    @GetMapping("/status/{processInstanceId}")
    public ResponseEntity<Map<String, Object>> getStatus(@PathVariable String processInstanceId) {
        logger.info("Getting status for process instance: {}", processInstanceId);
        
        try {
            AccountVerificationWorkflowModel model = workflowInstances.get(processInstanceId);
            
            if (model == null) {
                return ResponseEntity.notFound().build();
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("processInstanceId", processInstanceId);
            response.put("status", "ACTIVE");
            response.put("accountRequest", model.getAccountRequest());
            
            if (model.getCreditCheckResponse() != null) {
                response.put("creditCheckResponse", model.getCreditCheckResponse());
            }
            
            if (model.getKycResponse() != null) {
                response.put("kycResponse", model.getKycResponse());
            }
            
            if (model.getFraudCheckResponse() != null) {
                response.put("fraudCheckResponse", model.getFraudCheckResponse());
            }
            
            if (model.getAccountApprovalResponse() != null) {
                response.put("accountApprovalResponse", model.getAccountApprovalResponse());
            }
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to get status for process instance: {}", processInstanceId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("STATUS_ERROR", e.getMessage()));
        }
    }
    
    /**
     * Get all active workflow instances
     */
    @GetMapping("/instances")
    public ResponseEntity<Map<String, Object>> getInstances() {
        logger.info("Getting all active workflow instances");
        
        try {
            Map<String, Object> response = new HashMap<>();
            response.put("totalInstances", workflowInstances.size());
            response.put("instances", workflowInstances.values());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to get workflow instances", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("INSTANCES_ERROR", e.getMessage()));
        }
    }
    
    /**
     * Abort a workflow instance
     */
    @DeleteMapping("/abort/{processInstanceId}")
    public ResponseEntity<Map<String, Object>> abortWorkflow(@PathVariable String processInstanceId) {
        logger.info("Aborting workflow instance: {}", processInstanceId);
        
        try {
            AccountVerificationWorkflowModel model = workflowInstances.remove(processInstanceId);
            
            if (model == null) {
                return ResponseEntity.notFound().build();
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("processInstanceId", processInstanceId);
            response.put("status", "ABORTED");
            response.put("message", "Workflow instance aborted successfully");
            
            logger.info("Workflow instance aborted: {}", processInstanceId);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("Failed to abort workflow instance: {}", processInstanceId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("ABORT_ERROR", e.getMessage()));
        }
    }
    
    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "Bank Account Verification Service");
        response.put("timestamp", java.time.Instant.now());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get account types
     */
    @GetMapping("/account-types")
    public ResponseEntity<Map<String, Object>> getAccountTypes() {
        Map<String, Object> response = new HashMap<>();
        response.put("accountTypes", new String[]{
            "CHECKING", "SAVINGS", "MONEY_MARKET", "CD", "IRA"
        });
        response.put("timestamp", java.time.Instant.now());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Get employment statuses
     */
    @GetMapping("/employment-statuses")
    public ResponseEntity<Map<String, Object>> getEmploymentStatuses() {
        Map<String, Object> response = new HashMap<>();
        response.put("employmentStatuses", new String[]{
            "EMPLOYED", "SELF_EMPLOYED", "UNEMPLOYED", "RETIRED", "STUDENT"
        });
        response.put("timestamp", java.time.Instant.now());
        
        return ResponseEntity.ok(response);
    }
    
    
    /**
     * Start the verification process (simplified version)
     */
    private void startVerificationProcess(AccountVerificationWorkflowModel model) {
        // This is a simplified version - in a real implementation, this would be handled by Kogito
        new Thread(() -> {
            try {
                // Step 1: Credit Check
                CreditCheckResponse creditResponse = verificationService.performCreditCheck(model.getAccountRequest());
                model.setCreditCheckResponse(creditResponse);
                
                if (!creditResponse.isApproved()) {
                    logger.info("Credit check failed for request: {}", model.getAccountRequest().getRequestId());
                    return;
                }
                
                // Step 2: KYC Verification
                KYCResponse kycResponse = verificationService.performKYCVerification(model.getAccountRequest());
                model.setKycResponse(kycResponse);
                
                if (!kycResponse.isVerified()) {
                    logger.info("KYC verification failed for request: {}", model.getAccountRequest().getRequestId());
                    return;
                }
                
                // Step 3: Fraud Check
                FraudCheckResponse fraudResponse = verificationService.performFraudCheck(model.getAccountRequest());
                model.setFraudCheckResponse(fraudResponse);
                
                if (!fraudResponse.isClean()) {
                    logger.info("Fraud check failed for request: {}", model.getAccountRequest().getRequestId());
                    return;
                }
                
                // Step 4: Account Approval
                AccountApprovalResponse approvalResponse = new AccountApprovalResponse();
                approvalResponse.setApproved(true);
                approvalResponse.setResponseCode("APPROVED");
                approvalResponse.setResponseMessage("Account verification completed successfully");
                approvalResponse.setAccountNumber("ACC" + System.currentTimeMillis());
                approvalResponse.setRoutingNumber("123456789");
                approvalResponse.setAccountType(model.getAccountRequest().getAccountType());
                approvalResponse.setApprovalLevel("AUTO");
                approvalResponse.setRiskAssessment("LOW");
                approvalResponse.setComplianceStatus("COMPLIANT");
                
                model.setAccountApprovalResponse(approvalResponse);
                
                logger.info("Account verification completed successfully for request: {}", 
                           model.getAccountRequest().getRequestId());
                
            } catch (Exception e) {
                logger.error("Error during verification process for request: {}", 
                           model.getAccountRequest().getRequestId(), e);
            }
        }).start();
    }
    
    private Map<String, Object> createErrorResponse(String errorCode, String errorMessage) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("errorCode", errorCode);
        errorResponse.put("errorMessage", errorMessage);
        errorResponse.put("timestamp", java.time.Instant.now());
        return errorResponse;
    }
}