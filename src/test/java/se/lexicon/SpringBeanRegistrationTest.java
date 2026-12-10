package se.lexicon;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import se.lexicon.calculator.StandardDomesticShipping;
import se.lexicon.calculator.ExpressInternationalShipping;
import se.lexicon.config.AppConfig;
import se.lexicon.service.ShippingCalculatorFactory;
import se.lexicon.service.ShippingService;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SpringBeanRegistrationTest {

    @Test
    void shouldRegisterAllRequiredBeans() {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            assertNotNull(context.getBean(StandardDomesticShipping.class));
            assertNotNull(context.getBean(ExpressInternationalShipping.class));
            assertNotNull(context.getBean(ShippingCalculatorFactory.class));
            assertNotNull(context.getBean(ShippingService.class));
        }
    }
}
