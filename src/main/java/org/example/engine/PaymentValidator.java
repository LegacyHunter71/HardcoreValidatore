package org.example.engine;

import org.example.context.PaymentContext;
import org.example.registry.ValidationRegistry;
import org.example.type.ValidationType;


import java.util.List;

public class PaymentValidator {

    private final ValidationRegistry registry;

    public PaymentValidator(ValidationRegistry registry) {
        this.registry = registry;
    }

    public void validate(PaymentContext context, List<ValidationType> steps) {
        for (ValidationType step : steps) {
            registry.get(step).validate(context);
        }
    }
}

