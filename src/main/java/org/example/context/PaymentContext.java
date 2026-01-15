package org.example.context;

import java.math.BigDecimal;

public record PaymentContext(
        BigDecimal amount,
        String currency,
        String customerStatus
) {}

