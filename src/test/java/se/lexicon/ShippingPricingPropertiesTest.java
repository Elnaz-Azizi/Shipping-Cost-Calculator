package se.lexicon;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.MapPropertySource;
import se.lexicon.config.AppConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingService;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShippingPricingPropertiesTest {

    @Test
    void shippingQuotesUseOverriddenPricingProperties() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
            context.getEnvironment().getPropertySources().addFirst(new MapPropertySource(
                    "testPricing", Map.of(
                    "shipping.domestic.standard.base-cost", "8.0",
                    "shipping.domestic.standard.cost-per-kg", "2.0",
                    "shipping.international.express.base-cost", "30.0",
                    "shipping.international.express.cost-per-kg", "5.0"
            )));
            context.register(AppConfig.class);
            context.refresh();

            ShippingService service = context.getBean(ShippingService.class);
            assertEquals(28.0, service.quote(new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 10.0)), 0.000001);
            assertEquals(105.0, service.quote(new ShippingRequest(Destination.INTERNATIONAL, Speed.EXPRESS, 15.0)), 0.000001);
        }
    }
}
