package com.bank.account.verification;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Data model for bank account verification request
 */
public class AccountVerificationRequest {
    
    private String customerId;
    private String firstName;
    private String lastName;
    private String ssn;
    private LocalDate dateOfBirth;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String accountType;
    private BigDecimal initialDeposit;
    private String employmentStatus;
    private BigDecimal annualIncome;
    private String employerName;
    private String requestId;
    private LocalDate requestDate;
    
    public AccountVerificationRequest() {
        // Default constructor for Kogito
        this.requestDate = LocalDate.now();
    }
    
    public AccountVerificationRequest(String customerId, String firstName, String lastName, 
                                   String ssn, LocalDate dateOfBirth, String accountType) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.ssn = ssn;
        this.dateOfBirth = dateOfBirth;
        this.accountType = accountType;
        this.requestId = java.util.UUID.randomUUID().toString();
        this.requestDate = LocalDate.now();
    }
    
    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getSsn() {
        return ssn;
    }
    
    public void setSsn(String ssn) {
        this.ssn = ssn;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getZipCode() {
        return zipCode;
    }
    
    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    
    public BigDecimal getInitialDeposit() {
        return initialDeposit;
    }
    
    public void setInitialDeposit(BigDecimal initialDeposit) {
        this.initialDeposit = initialDeposit;
    }
    
    public String getEmploymentStatus() {
        return employmentStatus;
    }
    
    public void setEmploymentStatus(String employmentStatus) {
        this.employmentStatus = employmentStatus;
    }
    
    public BigDecimal getAnnualIncome() {
        return annualIncome;
    }
    
    public void setAnnualIncome(BigDecimal annualIncome) {
        this.annualIncome = annualIncome;
    }
    
    public String getEmployerName() {
        return employerName;
    }
    
    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }
    
    public String getRequestId() {
        return requestId;
    }
    
    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }
    
    public LocalDate getRequestDate() {
        return requestDate;
    }
    
    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AccountVerificationRequest that = (AccountVerificationRequest) o;
        return Objects.equals(customerId, that.customerId) &&
               Objects.equals(firstName, that.firstName) &&
               Objects.equals(lastName, that.lastName) &&
               Objects.equals(ssn, that.ssn) &&
               Objects.equals(dateOfBirth, that.dateOfBirth) &&
               Objects.equals(email, that.email) &&
               Objects.equals(phoneNumber, that.phoneNumber) &&
               Objects.equals(address, that.address) &&
               Objects.equals(city, that.city) &&
               Objects.equals(state, that.state) &&
               Objects.equals(zipCode, that.zipCode) &&
               Objects.equals(accountType, that.accountType) &&
               Objects.equals(initialDeposit, that.initialDeposit) &&
               Objects.equals(employmentStatus, that.employmentStatus) &&
               Objects.equals(annualIncome, that.annualIncome) &&
               Objects.equals(employerName, that.employerName) &&
               Objects.equals(requestId, that.requestId) &&
               Objects.equals(requestDate, that.requestDate);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(customerId, firstName, lastName, ssn, dateOfBirth, email, phoneNumber, 
                           address, city, state, zipCode, accountType, initialDeposit, 
                           employmentStatus, annualIncome, employerName, requestId, requestDate);
    }
    
    @Override
    public String toString() {
        return "AccountVerificationRequest{" +
               "customerId='" + customerId + '\'' +
               ", firstName='" + firstName + '\'' +
               ", lastName='" + lastName + '\'' +
               ", ssn='" + maskSsn(ssn) + '\'' +
               ", dateOfBirth=" + dateOfBirth +
               ", email='" + email + '\'' +
               ", phoneNumber='" + phoneNumber + '\'' +
               ", address='" + address + '\'' +
               ", city='" + city + '\'' +
               ", state='" + state + '\'' +
               ", zipCode='" + zipCode + '\'' +
               ", accountType='" + accountType + '\'' +
               ", initialDeposit=" + initialDeposit +
               ", employmentStatus='" + employmentStatus + '\'' +
               ", annualIncome=" + annualIncome +
               ", employerName='" + employerName + '\'' +
               ", requestId='" + requestId + '\'' +
               ", requestDate=" + requestDate +
               '}';
    }
    
    private String maskSsn(String ssn) {
        if (ssn == null || ssn.length() < 4) {
            return "***-**-****";
        }
        return "***-**-" + ssn.substring(ssn.length() - 4);
    }
}
