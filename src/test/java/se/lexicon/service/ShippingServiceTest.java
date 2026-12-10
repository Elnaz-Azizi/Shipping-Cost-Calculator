
package se.lexicon.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.config.AppConfig;

class ShippingServiceTest {

    @Test
    void springShouldCreateShippingService() {

        try (var context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            ShippingService service =
                    context.getBean(ShippingService.class);

            assertNotNull(service);
        }
    }

    @Test
    void shouldCalculateDomesticStandardShipping() {

        try (var context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            ShippingService service =
                    context.getBean(ShippingService.class);

            ShippingRequest request =
                    new ShippingRequest(
                            Destination.DOMESTIC,
                            Speed.STANDARD,
                            10.0
                    );

            double cost = service.quote(request);

            assertTrue(cost > 0);
        }
    }

    @Test
    void shouldCalculateInternationalExpressShipping() {

        try (var context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            ShippingService service =
                    context.getBean(ShippingService.class);

            ShippingRequest request =
                    new ShippingRequest(
                            Destination.INTERNATIONAL,
                            Speed.EXPRESS,
                            15.0
                    );

            double cost = service.quote(request);

            assertTrue(cost > 0);
        }
    }
    @Test
    void shouldInjectShippingDependencies() {

        try (var context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            ShippingService service =
                    context.getBean(ShippingService.class);

            ShippingCalculatorFactory factory =
                    context.getBean(ShippingCalculatorFactory.class);

            assertNotNull(service);
            assertNotNull(factory);
        }
    }
}
