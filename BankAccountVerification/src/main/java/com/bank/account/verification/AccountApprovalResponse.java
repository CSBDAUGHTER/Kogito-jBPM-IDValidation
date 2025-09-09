package com.bank.account.verification;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Response model for final account approval
 */
public class AccountApprovalResponse {
    
    private boolean approved;
    private String responseCode;
    private String responseMessage;
    private LocalDateTime timestamp;
    private String transactionId;
    private String accountNumber;
    private String routingNumber;
    private String accountType;
    private String approvalLevel;
    private String riskAssessment;
    private String complianceStatus;
    private String rejectionReason;
    
    public AccountApprovalResponse() {
        // Default constructor for Kogito
        this.timestamp = LocalDateTime.now();
    }
    
    public AccountApprovalResponse(boolean approved, String responseCode, String responseMessage) {
        this.approved = approved;
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
        this.timestamp = LocalDateTime.now();
        this.transactionId = java.util.UUID.randomUUID().toString();
    }
    
    // Getters and Setters
    public boolean isApproved() {
        return approved;
    }
    
    public void setApproved(boolean approved) {
        this.approved = approved;
    }
    
    public String getResponseCode() {
        return responseCode;
    }
    
    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }
    
    public String getResponseMessage() {
        return responseMessage;
    }
    
    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    
    public String getRoutingNumber() {
        return routingNumber;
    }
    
    public void setRoutingNumber(String routingNumber) {
        this.routingNumber = routingNumber;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    
    public String getApprovalLevel() {
        return approvalLevel;
    }
    
    public void setApprovalLevel(String approvalLevel) {
        this.approvalLevel = approvalLevel;
    }
    
    public String getRiskAssessment() {
        return riskAssessment;
    }
    
    public void setRiskAssessment(String riskAssessment) {
        this.riskAssessment = riskAssessment;
    }
    
    public String getComplianceStatus() {
        return complianceStatus;
    }
    
    public void setComplianceStatus(String complianceStatus) {
        this.complianceStatus = complianceStatus;
    }
    
    public String getRejectionReason() {
        return rejectionReason;
    }
    
    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AccountApprovalResponse that = (AccountApprovalResponse) o;
        return approved == that.approved &&
               Objects.equals(responseCode, that.responseCode) &&
               Objects.equals(responseMessage, that.responseMessage) &&
               Objects.equals(timestamp, that.timestamp) &&
               Objects.equals(transactionId, that.transactionId) &&
               Objects.equals(accountNumber, that.accountNumber) &&
               Objects.equals(routingNumber, that.routingNumber) &&
               Objects.equals(accountType, that.accountType) &&
               Objects.equals(approvalLevel, that.approvalLevel) &&
               Objects.equals(riskAssessment, that.riskAssessment) &&
               Objects.equals(complianceStatus, that.complianceStatus) &&
               Objects.equals(rejectionReason, that.rejectionReason);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(approved, responseCode, responseMessage, timestamp, transactionId, 
                           accountNumber, routingNumber, accountType, approvalLevel, 
                           riskAssessment, complianceStatus, rejectionReason);
    }
    
    @Override
    public String toString() {
        return "AccountApprovalResponse{" +
               "approved=" + approved +
               ", responseCode='" + responseCode + '\'' +
               ", responseMessage='" + responseMessage + '\'' +
               ", timestamp=" + timestamp +
               ", transactionId='" + transactionId + '\'' +
               ", accountNumber='" + accountNumber + '\'' +
               ", routingNumber='" + routingNumber + '\'' +
               ", accountType='" + accountType + '\'' +
               ", approvalLevel='" + approvalLevel + '\'' +
               ", riskAssessment='" + riskAssessment + '\'' +
               ", complianceStatus='" + complianceStatus + '\'' +
               ", rejectionReason='" + rejectionReason + '\'' +
               '}';
    }
}
