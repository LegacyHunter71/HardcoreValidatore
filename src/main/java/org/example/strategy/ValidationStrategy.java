package org.example.strategy;

import org.example.context.PaymentContext;
import org.example.type.ValidationType;


public abstract class ValidationStrategy {
    public abstract ValidationType getType();

    public abstract void validate(PaymentContext context);
}
