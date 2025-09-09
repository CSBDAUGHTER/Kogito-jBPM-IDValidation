package com.bank.account.verification;

// import org.kie.kogito.process.ProcessInstance;
// import org.kie.kogito.Model;

/**
 * Workflow model class for account verification process
 * This class holds all the variables used in the workflow
 */
public class AccountVerificationWorkflowModel {
    
    private AccountVerificationRequest accountRequest;
    private CreditCheckResponse creditCheckResponse;
    private KYCResponse kycResponse;
    private FraudCheckResponse fraudCheckResponse;
    private AccountApprovalResponse accountApprovalResponse;
    
    // Process instance reference (temporary)
    private String processInstanceId;
    
    public AccountVerificationWorkflowModel() {
        // Default constructor for Kogito
    }
    
    // Getters and Setters
    public AccountVerificationRequest getAccountRequest() {
        return accountRequest;
    }
    
    public void setAccountRequest(AccountVerificationRequest accountRequest) {
        this.accountRequest = accountRequest;
    }
    
    public CreditCheckResponse getCreditCheckResponse() {
        return creditCheckResponse;
    }
    
    public void setCreditCheckResponse(CreditCheckResponse creditCheckResponse) {
        this.creditCheckResponse = creditCheckResponse;
    }
    
    public KYCResponse getKycResponse() {
        return kycResponse;
    }
    
    public void setKycResponse(KYCResponse kycResponse) {
        this.kycResponse = kycResponse;
    }
    
    public FraudCheckResponse getFraudCheckResponse() {
        return fraudCheckResponse;
    }
    
    public void setFraudCheckResponse(FraudCheckResponse fraudCheckResponse) {
        this.fraudCheckResponse = fraudCheckResponse;
    }
    
    public AccountApprovalResponse getAccountApprovalResponse() {
        return accountApprovalResponse;
    }
    
    public void setAccountApprovalResponse(AccountApprovalResponse accountApprovalResponse) {
        this.accountApprovalResponse = accountApprovalResponse;
    }
    
    public String getProcessInstanceId() {
        return processInstanceId;
    }
    
    public void setProcessInstanceId(String processInstanceId) {
        this.processInstanceId = processInstanceId;
    }
    
    @Override
    public String toString() {
        return "AccountVerificationWorkflowModel{" +
               "accountRequest=" + accountRequest +
               ", creditCheckResponse=" + creditCheckResponse +
               ", kycResponse=" + kycResponse +
               ", fraudCheckResponse=" + fraudCheckResponse +
               ", accountApprovalResponse=" + accountApprovalResponse +
               '}';
    }
}
