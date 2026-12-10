
# Shipping Cost Calculator – Task Checklist

## Anas – Configure the Spring Container
- [ ] Create the Spring configuration class.
- [ ] Configure component scanning or Java-based bean configuration.
- [ ] Set up the Spring Application Context.
- [ ] Ensure Spring can discover and manage application components.

## Padma – Register Application Classes as Spring Beans (Wait for Anas)
- [ ] Register shipping calculator implementations as Spring beans.
- [ ] Register `ShippingCalculatorFactory` as a Spring bean.
- [ ] Register `ShippingService` as a Spring bean.
- [ ] Use appropriate annotations such as `@Component` and `@Service`.
- [ ] Verify that Spring can create all required beans.

## Tukue – Implement Constructor-Based Dependency Injection (Wait for Anas and Padma)
- [ ] Update `ShippingCalculatorFactory` to receive calculator implementations through its constructor.
- [ ] Update `ShippingService` to receive `ShippingCalculatorFactory` through its constructor.
- [ ] Use Spring to inject the required dependencies.
- [ ] Remove unnecessary manual dependency assignments.
- [ ] Verify that dependencies are correctly injected.

## Jay – Transfer Object Creation to the IoC Container (Wait for Anas, Padma and Anas)
- [ ] Refactor the `main` method.
- [ ] Remove manual object creation using `new` for application components.
- [ ] Initialize the Spring Application Context.
- [ ] Retrieve `ShippingService` from the Spring Container.
- [ ] Use the retrieved service to execute shipping calculations.

## Carl – Integration and Verification (Wait for everyone)
- [ ] Integrate the work from Users 1–4.
- [ ] Verify that all required beans are registered.
- [ ] Verify that constructor injection works correctly.
- [ ] Verify that the factory selects the correct shipping calculator.
- [ ] Test Standard Domestic Shipping.
- [ ] Test Express International Shipping.
- [ ] Confirm that shipping costs remain unchanged after refactoring.
- [ ] Ensure the application runs successfully using Spring.

---

## Final Project Acceptance Checklist
- [ ] Spring IoC Container is configured.
- [ ] Application classes are registered as Spring beans.
- [ ] Constructor-based dependency injection is implemented.
- [ ] Factory receives calculator dependencies from Spring.
- [ ] Service receives its factory dependency from Spring.
- [ ] Main method no longer manually creates application objects.
- [ ] Spring manages the complete object graph.
- [ ] Original shipping calculation logic remains unchanged.
- [ ] Both shipping strategies work correctly.
