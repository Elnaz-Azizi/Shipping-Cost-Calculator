# Shipping Cost Calculator – Workshop Report

## Group 4 – Spring Core Workshop

## 1. Introduction

The purpose of this workshop is to refactor an existing
Java Shipping Cost Calculator using Spring Core.

The objective is to replace manual object creation
and dependency management with the Spring IoC Container,
while preserving the original shipping calculation logic.

## 2. Team Members and Responsibilities

### Mandatory Requirements

| Member | Responsibility |
|---|---|
| Anas | Spring Container Configuration |
| Padma | Spring Bean Registration |
| Tukue | Constructor-Based Dependency Injection |
| Jay | Transfer Object Creation to IoC and Documentation |
| Carl | Team Leader, Integration and Verification |

### Optional Requirements

| Member | Responsibility |
|---|---|
| Padma | Additional Shipping Strategies |
| Tukue | Bean Creation Logging |
| Anas | Externalised Shipping Prices |
| Jay | Development and Production Profiles |
| Carl | Final Integration and Testing |

## 3. Application Architecture

The application consists of the following components:

- `Main` – Application entry point.
- `ShippingService` – Handles shipping requests.
- `ShippingCalculatorFactory` – Selects the appropriate calculator.
- `ShippingCostCalculator` – Defines the calculator interface.
- `StandardDomesticShipping` – Calculates domestic standard shipping.
- `ExpressInternationalShipping` – Calculates international express shipping.
- `ShippingRequest` – Contains shipping request information.

## 4. Mandatory Implementation

### 4.1 Spring Container Configuration – Anas

- Added the Spring Context dependency to `pom.xml`.
- Created the `AppConfig` configuration class.
- Configured `@Configuration` and `@ComponentScan`.
- Enabled automatic discovery of Spring components.
- Configured GitHub Actions CI using Java 25 and Maven.

**Status:** Implemented, merged and locally verified.

### 4.2 Spring Bean Registration – Padma

- Registered the shipping calculators using `@Component`.
- Registered the factory using `@Component`.
- Registered the service using `@Service`.
- Added JUnit and a Spring bean registration test.

**Status:** Implemented, merged and locally verified.

### 4.3 Constructor-Based Dependency Injection – Tukue

- Verified the existing constructor-based dependency structure.
- Documented automatic dependency injection by Spring.
- Retained final dependency fields.
- Added seven test cases to verify dependency injection
  and shipping calculations.

**Status:** Implemented, merged and locally verified.

### 4.4 Transfer Object Creation to IoC – Jay

- Refactored `Main.java`.
- Removed manual creation of application components.
- Initialised the Spring Application Context.
- Retrieved and used the Spring-managed `ShippingService`.

**Status:** Implemented and locally verified.
Awaiting integration into main.

### 4.5 Integration and Verification – Carl

- Review and merge team pull requests.
- Integrate the individual implementations.
- Verify application functionality.
- Perform final integration testing.

**Status:** In progress.

## 5. Refactored Application Architecture

Spring manages the creation and injection of
application components.

Main starts the Spring Application Context,
retrieves the ShippingService and submits
shipping requests.

## 6. Testing and Results

### 6.1 Shipping Calculation Verification

| Destination | Speed | Weight | Before | After |
|---|---|---|---:|---:|
| Domestic | Standard | 10 kg | 17.0 | 17.0 |
| International | Express | 15 kg | 92.5 | 92.5 |
| Domestic | Standard | 5 kg | 11.0 | 11.0 |
| International | Express | 20 kg | 115.0 | 115.0 |

All four original shipping calculations remain unchanged.

The application executed successfully with exit code 0.

### 6.2 Automated Testing

| Test Class | Test Cases | Result |
|---|---:|---|
| SpringBeanRegistrationTest | 1 | Passed |
| ConstructorInjectionTest | 7 | Passed |
| Total | 8 | Passed |

Maven: BUILD SUCCESS.

Final integration testing and Java 25 compatibility
verification remain pending.

## 7. Optional Implementation

### 7.1 Additional Shipping Strategies – Padma

- Domestic Express Shipping.
- International Standard Shipping.

**Status:** Pending.

### 7.2 Bean Creation Logging – Tukue

- Implement bean creation logging using `@PostConstruct`.

**Status:** Pending.

### 7.3 Externalised Shipping Prices – Anas

- Moved existing shipping prices to `application.properties`.
- Configured property loading in `AppConfig` and constructor injection using `@Value`.
- Preserved the original default rates and added a test for property overrides.
- Additional shipping strategies and profile-specific rates remain with their assigned owners.

**Status:** Implementation prepared; local and CI verification pending.

### 7.4 Development and Production Profiles – Jay

- Configure development and production Spring profiles.
- Support different shipping prices for each environment.

**Status:** Pending.

### 7.5 Final Integration and Testing – Carl

- Integrate the optional implementations.
- Verify application functionality and test results.

**Status:** Pending.

## 8. Team Collaboration

The team collaborated using individual feature branches,
regular commits, pull requests and code reviews.

Responsibilities were distributed among team members,
and dependent tasks were completed in an agreed order.

## 9. Conclusion

The team successfully implemented Spring Core concepts,
including:

- Inversion of Control.
- Spring bean registration.
- Component scanning.
- Constructor-based dependency injection.
- Spring Application Context management.

Local testing confirms that the original shipping
calculation results remain unchanged.

All eight automated test cases passed successfully.

The report will be finalised after integration testing
and completion of the optional requirements.