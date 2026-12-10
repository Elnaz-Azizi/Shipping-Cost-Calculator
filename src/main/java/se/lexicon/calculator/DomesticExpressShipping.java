
package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;

@Component
public class DomesticExpressShipping implements ShippingCostCalculator {

    @PostConstruct
    public void init() {
        System.out.println("Initialized bean: " + getClass().getSimpleName());
    }

    @Override
    public boolean supports(ShippingRequest req) {
        return req.destination() == Destination.DOMESTIC && req.speed() == Speed.EXPRESS;
    }

    @Override
    public double calculate(ShippingRequest req) {
        return 12.0 + 2.5 * req.weightKg();
    }
}
