package org.example;


import org.example.context.PaymentContext;
import org.example.engine.PaymentValidator;
import org.example.registry.ValidationRegistry;
import org.example.type.ValidationType;

import java.math.BigDecimal;
import java.util.List;

public class App {
    public static void main(String[] args) {
        ValidationRegistry registry = new ValidationRegistry();
        PaymentValidator validator = new PaymentValidator(registry);
        PaymentContext ctx = new PaymentContext(new BigDecimal("100"), "PLN", "VIP");
        validator.validate(ctx, List.of(ValidationType.AMOUNT, ValidationType.CURRENCY, ValidationType.CUSTOMER_STATUS));
    }
}