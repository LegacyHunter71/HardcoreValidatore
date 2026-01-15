package org.example.validators.dynamic;

import org.example.context.PaymentContext;
import org.example.strategy.ValidationStrategy;
import org.example.type.ValidationType;

import java.util.List;

public class CustomerStatusValidation extends ValidationStrategy {

    @Override
    public ValidationType getType() {
        return ValidationType.CUSTOMER_STATUS;
    }

    @Override
    public void validate(PaymentContext ctx) {
        if (!List.of("VIP", "REGULAR").contains(ctx.customerStatus())) {
            throw new RuntimeException("Invalid customer status");
        }
    }
}

