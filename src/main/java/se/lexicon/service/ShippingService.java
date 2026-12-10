package se.lexicon.service;

import se.lexicon.model.ShippingRequest;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    private final ShippingCalculatorFactory factory;

    /**
     * Spring injects the factory bean through this sole constructor.
     */
    public ShippingService(ShippingCalculatorFactory factory) {
        this.factory = factory;
    }

    public double quote(ShippingRequest req) {
        ShippingCostCalculator calc = factory.getCalculator(req);
        return calc.calculate(req);
    }
}
