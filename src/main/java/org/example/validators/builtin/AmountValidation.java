package org.example.validators.builtin;

import org.example.context.PaymentContext;
import org.example.strategy.ValidationStrategy;
import org.example.type.ValidationType;

import java.math.BigDecimal;

public class AmountValidation extends ValidationStrategy {
    @Override
    public ValidationType getType() {
        return ValidationType.AMOUNT;
    }

    @Override
    public void validate(PaymentContext ctx) {
        if (ctx.amount().compareTo(BigDecimal.ZERO) <= 0)
            throw new RuntimeException("Amount must be positive");
    }
}

