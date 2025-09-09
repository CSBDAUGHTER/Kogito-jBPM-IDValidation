package com.bank.account.verification;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Response model for credit check verification
 */
public class CreditCheckResponse {
    
    private boolean approved;
    private String responseCode;
    private String responseMessage;
    private LocalDateTime timestamp;
    private String transactionId;
    private String creditBureau;
    private BigDecimal creditScore;
    private String creditRating;
    private BigDecimal debtToIncomeRatio;
    private String creditHistory;
    private String riskLevel;
    private String rejectionReason;
    
    public CreditCheckResponse() {
        // Default constructor for Kogito
        this.timestamp = LocalDateTime.now();
    }
    
    public CreditCheckResponse(boolean approved, String responseCode, String responseMessage) {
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
    
    public String getCreditBureau() {
        return creditBureau;
    }
    
    public void setCreditBureau(String creditBureau) {
        this.creditBureau = creditBureau;
    }
    
    public BigDecimal getCreditScore() {
        return creditScore;
    }
    
    public void setCreditScore(BigDecimal creditScore) {
        this.creditScore = creditScore;
    }
    
    public String getCreditRating() {
        return creditRating;
    }
    
    public void setCreditRating(String creditRating) {
        this.creditRating = creditRating;
    }
    
    public BigDecimal getDebtToIncomeRatio() {
        return debtToIncomeRatio;
    }
    
    public void setDebtToIncomeRatio(BigDecimal debtToIncomeRatio) {
        this.debtToIncomeRatio = debtToIncomeRatio;
    }
    
    public String getCreditHistory() {
        return creditHistory;
    }
    
    public void setCreditHistory(String creditHistory) {
        this.creditHistory = creditHistory;
    }
    
    public String getRiskLevel() {
        return riskLevel;
    }
    
    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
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
        CreditCheckResponse that = (CreditCheckResponse) o;
        return approved == that.approved &&
               Objects.equals(responseCode, that.responseCode) &&
               Objects.equals(responseMessage, that.responseMessage) &&
               Objects.equals(timestamp, that.timestamp) &&
               Objects.equals(transactionId, that.transactionId) &&
               Objects.equals(creditBureau, that.creditBureau) &&
               Objects.equals(creditScore, that.creditScore) &&
               Objects.equals(creditRating, that.creditRating) &&
               Objects.equals(debtToIncomeRatio, that.debtToIncomeRatio) &&
               Objects.equals(creditHistory, that.creditHistory) &&
               Objects.equals(riskLevel, that.riskLevel) &&
               Objects.equals(rejectionReason, that.rejectionReason);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(approved, responseCode, responseMessage, timestamp, transactionId, 
                           creditBureau, creditScore, creditRating, debtToIncomeRatio, 
                           creditHistory, riskLevel, rejectionReason);
    }
    
    @Override
    public String toString() {
        return "CreditCheckResponse{" +
               "approved=" + approved +
               ", responseCode='" + responseCode + '\'' +
               ", responseMessage='" + responseMessage + '\'' +
               ", timestamp=" + timestamp +
               ", transactionId='" + transactionId + '\'' +
               ", creditBureau='" + creditBureau + '\'' +
               ", creditScore=" + creditScore +
               ", creditRating='" + creditRating + '\'' +
               ", debtToIncomeRatio=" + debtToIncomeRatio +
               ", creditHistory='" + creditHistory + '\'' +
               ", riskLevel='" + riskLevel + '\'' +
               ", rejectionReason='" + rejectionReason + '\'' +
               '}';
    }
}
