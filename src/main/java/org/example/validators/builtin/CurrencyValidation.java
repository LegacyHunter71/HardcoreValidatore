package org.example.validators.builtin;

import org.example.context.PaymentContext;
import org.example.strategy.ValidationStrategy;
import org.example.type.ValidationType;


import java.util.List;

public class CurrencyValidation extends ValidationStrategy {

    @Override
    public ValidationType getType() {
        return ValidationType.CURRENCY;
    }

    @Override
    public void validate(PaymentContext context) {
        List<String> supported = List.of("PLN", "EUR", "USD");

        if (!supported.contains(context.currency())) {
            throw new RuntimeException("Unsupported currency: " + context.currency());
        }
    }
}

