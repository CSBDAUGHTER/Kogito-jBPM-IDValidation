# Bank Account Verification Workflow

A Kogito-based bank account verification workflow that integrates with Credit Bureau, KYC, and Fraud Detection services via REST APIs.

## Overview

This application implements a sequential account verification process where:
1. **Credit Check**: Validates creditworthiness with credit bureau
2. **KYC Verification**: Performs Know Your Customer compliance checks
3. **Fraud Check**: Analyzes for fraud indicators and risk assessment

The workflow only proceeds to the next step if the previous verification passes.

## Architecture

- **Kogito Workflow Engine**: Manages the BPMN workflow execution
- **Spring Boot**: Provides REST API and dependency injection
- **Quarkus**: Enables cloud-native deployment and performance
- **Gradle**: Build system with Kogito and Quarkus plugins
- **H2 Database**: In-memory database for development

## REST API Endpoints

### Start Account Verification
```http
POST /api/account-verification/start
Content-Type: application/json

{
  "customerId": "CUST123",
  "firstName": "John",
  "lastName": "Doe",
  "ssn": "123-45-6789",
  "dateOfBirth": "1990-01-15",
  "email": "john.doe@email.com",
  "phoneNumber": "555-123-4567",
  "address": "123 Main St",
  "city": "Anytown",
  "state": "CA",
  "zipCode": "12345",
  "accountType": "CHECKING",
  "initialDeposit": 1000.00,
  "employmentStatus": "EMPLOYED",
  "annualIncome": 75000.00,
  "employerName": "ABC Corp"
}
```

**Response:**
```json
{
  "processInstanceId": "uuid-here",
  "requestId": "uuid-here",
  "status": "STARTED",
  "message": "Account verification workflow started successfully"
}
```

### Get Workflow Status
```http
GET /api/account-verification/status/{processInstanceId}
```

**Response:**
```json
{
  "processInstanceId": "uuid-here",
  "status": "ACTIVE",
  "accountRequest": { ... },
  "creditCheckResponse": { ... },
  "kycResponse": { ... },
  "fraudCheckResponse": { ... },
  "accountApprovalResponse": { ... }
}
```

### Get All Instances
```http
GET /api/account-verification/instances
```

### Abort Workflow
```http
DELETE /api/account-verification/abort/{processInstanceId}
```

### Health Check
```http
GET /api/account-verification/health
```

### Get Account Types
```http
GET /api/account-verification/account-types
```

### Get Employment Statuses
```http
GET /api/account-verification/employment-statuses
```

## External Service Integration

### Credit Bureau Service
- **Endpoint**: `POST {credit.service.url}/check`
- **Timeout**: 30 seconds (configurable)
- **Payload**: Customer details, SSN, address, income information

### KYC Service
- **Endpoint**: `POST {kyc.service.url}/verify`
- **Timeout**: 45 seconds (configurable)
- **Payload**: Customer details, contact information, address

### Fraud Detection Service
- **Endpoint**: `POST {fraud.service.url}/check`
- **Timeout**: 40 seconds (configurable)
- **Payload**: Customer details, contact information, address

## Configuration

### Application Properties
```properties
# External Service URLs
credit.service.url=http://localhost:8081/mock/credit
kyc.service.url=http://localhost:8082/mock/kyc
fraud.service.url=http://localhost:8083/mock/fraud

# Service Timeouts
credit.service.timeout=30000
kyc.service.timeout=45000
fraud.service.timeout=40000

# Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Kogito Configuration
kogito.service.url=http://localhost:8080
kogito.persistence.type=infinispan
```

## Building and Running

### Prerequisites
- Java 11 or higher
- Gradle 8.4 or higher

### Build
```bash
./gradlew build
```

### Run in Development
```bash
./gradlew runDev
```

### Run in Production
```bash
./gradlew runProd
```

### Run Tests
```bash
./gradlew test
```

### Build Native Image (Quarkus)
```bash
./gradlew build -Pnative
```

## Workflow Process

1. **Start Event**: Receives account verification request
2. **Credit Check**: Calls credit bureau service to validate creditworthiness
3. **Credit Decision**: If credit check fails, workflow ends with rejection
4. **KYC Verification**: If credit passes, calls KYC service for compliance
5. **KYC Decision**: If KYC fails, workflow ends with rejection
6. **Fraud Check**: If KYC passes, calls fraud detection service
7. **Fraud Decision**: If fraud check fails, workflow ends with rejection
8. **Account Approved**: If all verifications pass, account is approved

## Data Models

### AccountVerificationRequest
- Customer personal information (name, SSN, DOB)
- Contact details (email, phone, address)
- Account details (type, initial deposit)
- Employment information (status, income, employer)

### CreditCheckResponse
- Approval status and credit score
- Credit rating and debt-to-income ratio
- Risk level and rejection reasons

### KYCResponse
- Verification status for identity, address, phone, email
- Document verification status
- Compliance status and risk score

### FraudCheckResponse
- Clean status and risk assessment
- Fraud indicators and risk levels
- Device fingerprint and behavioral analysis

## Error Handling

The service includes comprehensive error handling for:
- **Client Errors (4xx)**: Invalid requests, authentication failures
- **Server Errors (5xx)**: Service unavailable, internal errors
- **Timeout Errors**: Connection timeouts, read timeouts
- **Network Errors**: Connection refused, DNS resolution failures

Each error type returns appropriate response codes and messages for debugging.

## Monitoring and Logging

- **Structured Logging**: JSON format with request IDs for tracing
- **Health Checks**: Built-in health endpoints for monitoring
- **Metrics**: Prometheus metrics available at `/metrics`
- **Process Management**: Kogito process management UI
- **Database Console**: H2 console available at `/h2-console`

## Security Considerations

- **SSN Masking**: SSNs are masked in logs for security
- **Request Tracing**: All requests include unique request IDs
- **Timeout Configuration**: Configurable timeouts prevent hanging requests
- **Error Sanitization**: Sensitive information is not exposed in error messages

## Development

### Project Structure
```
src/main/java/com/bank/account/verification/
├── BankAccountVerificationApplication.java    # Main application class
├── AccountVerificationWorkflowModel.java     # Kogito workflow model
├── controller/
│   └── AccountVerificationController.java    # REST controller
├── service/
│   └── AccountVerificationService.java       # Business logic
├── config/
│   └── RestClientConfig.java                 # REST client configuration
└── [data models]                             # Request/Response models
```

### Adding New Verification Steps

1. Create new response model class
2. Add service method in `AccountVerificationService`
3. Update BPMN workflow to include new step
4. Add configuration properties for new service
5. Update workflow model to include new response

## Database Schema

The application uses H2 in-memory database with the following entities:
- Account verification requests
- Credit check responses
- KYC verification responses
- Fraud check responses
- Account approval responses

## Testing

### Unit Tests
- Service layer tests with mocked external services
- Controller tests with Spring Boot Test
- Data model validation tests

### Integration Tests
- End-to-end workflow tests
- External service integration tests
- Database integration tests

## Deployment

### Docker Support
```dockerfile
FROM openjdk:11-jre-slim
COPY build/libs/bank-account-verification-*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

### Kubernetes Deployment
- ConfigMaps for external service URLs
- Secrets for API keys and credentials
- Service and Ingress configurations
- Health check endpoints

## License

This project is licensed under the Apache License 2.0.
