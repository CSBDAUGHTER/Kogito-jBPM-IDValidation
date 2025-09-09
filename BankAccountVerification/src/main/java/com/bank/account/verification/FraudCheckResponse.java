package com.bank.account.verification;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Response model for fraud check verification
 */
public class FraudCheckResponse {
    
    private boolean clean;
    private String responseCode;
    private String responseMessage;
    private LocalDateTime timestamp;
    private String transactionId;
    private String fraudProvider;
    private String riskScore;
    private String riskLevel;
    private String fraudIndicators;
    private String accountTakeoverRisk;
    private String identityTheftRisk;
    private String syntheticIdentityRisk;
    private String deviceFingerprint;
    private String behavioralAnalysis;
    private String rejectionReason;
    
    public FraudCheckResponse() {
        // Default constructor for Kogito
        this.timestamp = LocalDateTime.now();
    }
    
    public FraudCheckResponse(boolean clean, String responseCode, String responseMessage) {
        this.clean = clean;
        this.responseCode = responseCode;
        this.responseMessage = responseMessage;
        this.timestamp = LocalDateTime.now();
        this.transactionId = java.util.UUID.randomUUID().toString();
    }
    
    // Getters and Setters
    public boolean isClean() {
        return clean;
    }
    
    public void setClean(boolean clean) {
        this.clean = clean;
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
    
    public String getFraudProvider() {
        return fraudProvider;
    }
    
    public void setFraudProvider(String fraudProvider) {
        this.fraudProvider = fraudProvider;
    }
    
    public String getRiskScore() {
        return riskScore;
    }
    
    public void setRiskScore(String riskScore) {
        this.riskScore = riskScore;
    }
    
    public String getRiskLevel() {
        return riskLevel;
    }
    
    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
    
    public String getFraudIndicators() {
        return fraudIndicators;
    }
    
    public void setFraudIndicators(String fraudIndicators) {
        this.fraudIndicators = fraudIndicators;
    }
    
    public String getAccountTakeoverRisk() {
        return accountTakeoverRisk;
    }
    
    public void setAccountTakeoverRisk(String accountTakeoverRisk) {
        this.accountTakeoverRisk = accountTakeoverRisk;
    }
    
    public String getIdentityTheftRisk() {
        return identityTheftRisk;
    }
    
    public void setIdentityTheftRisk(String identityTheftRisk) {
        this.identityTheftRisk = identityTheftRisk;
    }
    
    public String getSyntheticIdentityRisk() {
        return syntheticIdentityRisk;
    }
    
    public void setSyntheticIdentityRisk(String syntheticIdentityRisk) {
        this.syntheticIdentityRisk = syntheticIdentityRisk;
    }
    
    public String getDeviceFingerprint() {
        return deviceFingerprint;
    }
    
    public void setDeviceFingerprint(String deviceFingerprint) {
        this.deviceFingerprint = deviceFingerprint;
    }
    
    public String getBehavioralAnalysis() {
        return behavioralAnalysis;
    }
    
    public void setBehavioralAnalysis(String behavioralAnalysis) {
        this.behavioralAnalysis = behavioralAnalysis;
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
        FraudCheckResponse that = (FraudCheckResponse) o;
        return clean == that.clean &&
               Objects.equals(responseCode, that.responseCode) &&
               Objects.equals(responseMessage, that.responseMessage) &&
               Objects.equals(timestamp, that.timestamp) &&
               Objects.equals(transactionId, that.transactionId) &&
               Objects.equals(fraudProvider, that.fraudProvider) &&
               Objects.equals(riskScore, that.riskScore) &&
               Objects.equals(riskLevel, that.riskLevel) &&
               Objects.equals(fraudIndicators, that.fraudIndicators) &&
               Objects.equals(accountTakeoverRisk, that.accountTakeoverRisk) &&
               Objects.equals(identityTheftRisk, that.identityTheftRisk) &&
               Objects.equals(syntheticIdentityRisk, that.syntheticIdentityRisk) &&
               Objects.equals(deviceFingerprint, that.deviceFingerprint) &&
               Objects.equals(behavioralAnalysis, that.behavioralAnalysis) &&
               Objects.equals(rejectionReason, that.rejectionReason);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(clean, responseCode, responseMessage, timestamp, transactionId, 
                           fraudProvider, riskScore, riskLevel, fraudIndicators, 
                           accountTakeoverRisk, identityTheftRisk, syntheticIdentityRisk, 
                           deviceFingerprint, behavioralAnalysis, rejectionReason);
    }
    
    @Override
    public String toString() {
        return "FraudCheckResponse{" +
               "clean=" + clean +
               ", responseCode='" + responseCode + '\'' +
               ", responseMessage='" + responseMessage + '\'' +
               ", timestamp=" + timestamp +
               ", transactionId='" + transactionId + '\'' +
               ", fraudProvider='" + fraudProvider + '\'' +
               ", riskScore='" + riskScore + '\'' +
               ", riskLevel='" + riskLevel + '\'' +
               ", fraudIndicators='" + fraudIndicators + '\'' +
               ", accountTakeoverRisk='" + accountTakeoverRisk + '\'' +
               ", identityTheftRisk='" + identityTheftRisk + '\'' +
               ", syntheticIdentityRisk='" + syntheticIdentityRisk + '\'' +
               ", deviceFingerprint='" + deviceFingerprint + '\'' +
               ", behavioralAnalysis='" + behavioralAnalysis + '\'' +
               ", rejectionReason='" + rejectionReason + '\'' +
               '}';
    }
}
