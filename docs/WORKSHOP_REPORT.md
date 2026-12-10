# Shipping Cost Calculator – Workshop Report

## Group 4 – Spring Core Workshop

## 1. Introduction

The purpose of this workshop is to refactor an existing
Java Shipping Cost Calculator application using Spring Core.

The original application uses manual object creation
and dependency management. The objective is to transfer
these responsibilities to the Spring IoC Container by
implementing Spring bean registration and constructor-based
dependency injection.

The original shipping calculation logic must remain
unchanged throughout the refactoring process.

## 2. Team Members and Responsibilities

| Member | Responsibility |
|---|---|
| Anas | Spring Container Configuration |
| Padma | Spring Bean Registration |
| Tukue | Constructor-Based Dependency Injection |
| Jay | Transfer Object Creation to the IoC Container and Report Documentation |
| Carl | Team Leader, Integration and Verification |

## 3. Original Application Architecture

The original application consists of the following components:

- Main: Creates and connects application components manually.
- ShippingService: Handles shipping calculation requests.
- ShippingCalculatorFactory: Selects the appropriate calculator.
- ShippingCostCalculator: Defines the calculator interface.
- StandardDomesticShipping: Calculates domestic standard shipping.
- ExpressInternationalShipping: Calculates international express shipping.
- ShippingRequest: Holds destination, speed and package weight.

## 4. Original Application Verification

Before refactoring, the original application was successfully
executed to establish a baseline for testing.

| Destination | Speed | Weight | Shipping Cost |
|---|---|---|---:|
| Domestic | Standard | 10 kg | 17.0 |
| International | Express | 15 kg | 92.5 |
| Domestic | Standard | 5 kg | 11.0 |
| International | Express | 20 kg | 115.0 |

The application completed successfully with exit code 0.

These results will be used to verify that the original
business logic remains unchanged after refactoring.

## 5. Spring Core Implementation

### 5.1 Spring Container Configuration – Anas

Anas configured the Spring IoC Container by:

- Adding the Spring Context dependency to pom.xml.
- Configuring Spring version 7.0.11.
- Creating the AppConfig configuration class.
- Using @Configuration to define the Spring configuration.
- Using @ComponentScan("se.lexicon") to enable automatic
  discovery of Spring components.

These changes establish the foundation for Spring bean
registration and constructor-based dependency injection.

Implementation merged into main.
Final integration testing pending.

### 5.2 Spring Bean Registration – Padma

Padma implemented Spring bean registration by:

- Adding @Component to StandardDomesticShipping.
- Adding @Component to ExpressInternationalShipping.
- Adding @Component to ShippingCalculatorFactory.
- Adding @Service to ShippingService.
- Adding the JUnit 5.13.4 test dependency to pom.xml.
- Creating SpringBeanRegistrationTest to verify that
  all four required beans can be retrieved from the
  Spring Application Context.

These changes allow Spring to discover and manage
the application components automatically.

The original shipping calculation logic remains unchanged.

Implementation reviewed and merged into main via PR #3.
Final integration testing pending.

### 5.3 Constructor-Based Dependency Injection – Tukue

Tukue implemented and verified the constructor-based
dependency injection structure by:

- Retaining the existing constructor in
  ShippingCalculatorFactory.
- Retaining the existing constructor in ShippingService.
- Documenting how Spring automatically injects dependencies.
- Retaining final dependency fields.
- Confirming that @Autowired is unnecessary for classes
  with a single constructor.
- Creating ConstructorInjectionTest with seven test cases.

The tests cover:

- Spring-managed calculator instances.
- All four original shipping prices.
- Unsupported shipping combinations.

The original business logic remains unchanged.

Implementation reviewed.
Awaiting merge and final integration testing.

### 5.4 Transfer Object Creation to IoC Container – Jay

Pending implementation.

### 5.5 Integration and Verification – Carl

Pending implementation.

## 6. Testing and Results

Final testing pending.

## 7. Challenges and Solutions

To be completed during the workshop.

## 8. Team Collaboration

To be completed during the workshop.

## 9. Conclusion

To be completed after final integration and verification.