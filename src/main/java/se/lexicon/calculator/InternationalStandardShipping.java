package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;

@Component
public class InternationalStandardShipping implements ShippingCostCalculator {

    @PostConstruct
    public void init() {
        System.out.println("Initialized bean: " + getClass().getSimpleName());
    }

    @Override
    public boolean supports(ShippingRequest req) {
        return req.destination() == Destination.INTERNATIONAL && req.speed() == Speed.STANDARD;
    }

    @Override
    public double calculate(ShippingRequest req) {
        return 18.0 + 3.0 * req.weightKg();
    }
}
