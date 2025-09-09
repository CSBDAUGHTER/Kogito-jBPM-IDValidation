package com.bank.account.verification;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Response model for KYC (Know Your Customer) verification
 */
public class KYCResponse {
    
    private boolean verified;
    private String responseCode;
    private String responseMessage;
    private LocalDateTime timestamp;
    private String transactionId;
    private String kycProvider;
    private String identityVerificationStatus;
    private String addressVerificationStatus;
    private String phoneVerificationStatus;
    private String emailVerificationStatus;
    private String documentVerificationStatus;
    private String riskScore;
    private String complianceStatus;
    private String rejectionReason;
    
    public KYCResponse() {
        // Default constructor for Kogito
        this.timestamp = LocalDateTime.now();
    }
    
    public KYCResponse(boolean verified, String responseCode, String responseMessage) {
        this.verified = verified;
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
        this.timestamp = LocalDateTime.now();
        this.transactionId = java.util.UUID.randomUUID().toString();
    }
    
    // Getters and Setters
    public boolean isVerified() {
        return verified;
    }
    
    public void setVerified(boolean verified) {
        this.verified = verified;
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
    
    public String getKycProvider() {
        return kycProvider;
    }
    
    public void setKycProvider(String kycProvider) {
        this.kycProvider = kycProvider;
    }
    
    public String getIdentityVerificationStatus() {
        return identityVerificationStatus;
    }
    
    public void setIdentityVerificationStatus(String identityVerificationStatus) {
        this.identityVerificationStatus = identityVerificationStatus;
    }
    
    public String getAddressVerificationStatus() {
        return addressVerificationStatus;
    }
    
    public void setAddressVerificationStatus(String addressVerificationStatus) {
        this.addressVerificationStatus = addressVerificationStatus;
    }
    
    public String getPhoneVerificationStatus() {
        return phoneVerificationStatus;
    }
    
    public void setPhoneVerificationStatus(String phoneVerificationStatus) {
        this.phoneVerificationStatus = phoneVerificationStatus;
    }
    
    public String getEmailVerificationStatus() {
        return emailVerificationStatus;
    }
    
    public void setEmailVerificationStatus(String emailVerificationStatus) {
        this.emailVerificationStatus = emailVerificationStatus;
    }
    
    public String getDocumentVerificationStatus() {
        return documentVerificationStatus;
    }
    
    public void setDocumentVerificationStatus(String documentVerificationStatus) {
        this.documentVerificationStatus = documentVerificationStatus;
    }
    
    public String getRiskScore() {
        return riskScore;
    }
    
    public void setRiskScore(String riskScore) {
        this.riskScore = riskScore;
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
        KYCResponse that = (KYCResponse) o;
        return verified == that.verified &&
               Objects.equals(responseCode, that.responseCode) &&
               Objects.equals(responseMessage, that.responseMessage) &&
               Objects.equals(timestamp, that.timestamp) &&
               Objects.equals(transactionId, that.transactionId) &&
               Objects.equals(kycProvider, that.kycProvider) &&
               Objects.equals(identityVerificationStatus, that.identityVerificationStatus) &&
               Objects.equals(addressVerificationStatus, that.addressVerificationStatus) &&
               Objects.equals(phoneVerificationStatus, that.phoneVerificationStatus) &&
               Objects.equals(emailVerificationStatus, that.emailVerificationStatus) &&
               Objects.equals(documentVerificationStatus, that.documentVerificationStatus) &&
               Objects.equals(riskScore, that.riskScore) &&
               Objects.equals(complianceStatus, that.complianceStatus) &&
               Objects.equals(rejectionReason, that.rejectionReason);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(verified, responseCode, responseMessage, timestamp, transactionId, 
                           kycProvider, identityVerificationStatus, addressVerificationStatus, 
                           phoneVerificationStatus, emailVerificationStatus, documentVerificationStatus, 
                           riskScore, complianceStatus, rejectionReason);
    }
    
    @Override
    public String toString() {
        return "KYCResponse{" +
               "verified=" + verified +
               ", responseCode='" + responseCode + '\'' +
               ", responseMessage='" + responseMessage + '\'' +
               ", timestamp=" + timestamp +
               ", transactionId='" + transactionId + '\'' +
               ", kycProvider='" + kycProvider + '\'' +
               ", identityVerificationStatus='" + identityVerificationStatus + '\'' +
               ", addressVerificationStatus='" + addressVerificationStatus + '\'' +
               ", phoneVerificationStatus='" + phoneVerificationStatus + '\'' +
               ", emailVerificationStatus='" + emailVerificationStatus + '\'' +
               ", documentVerificationStatus='" + documentVerificationStatus + '\'' +
               ", riskScore='" + riskScore + '\'' +
               ", complianceStatus='" + complianceStatus + '\'' +
               ", rejectionReason='" + rejectionReason + '\'' +
               '}';
    }
}
