package org.example.registry;

import org.example.strategy.ValidationStrategy;
import org.example.type.ValidationType;
import org.example.validators.builtin.AmountValidation;
import org.example.validators.builtin.CurrencyValidation;
import org.reflections.Reflections;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ValidationRegistry {

    private final Map<ValidationType, ValidationStrategy> strategies = new HashMap<>();

    public ValidationRegistry() {
        registerBuiltins();
        registerDynamic();
        System.out.println("Loaded: " + strategies.keySet());
    }

    private void registerBuiltins() {
        strategies.put(ValidationType.AMOUNT, new AmountValidation());
        strategies.put(ValidationType.CURRENCY, new CurrencyValidation());
    }

    private void registerDynamic() {
        Reflections reflections = new Reflections("org.example.validators.dynamic");

        Set<Class<? extends ValidationStrategy>> classes =
                reflections.getSubTypesOf(ValidationStrategy.class);

        for (Class<? extends ValidationStrategy> clazz : classes) {
            try {
                ValidationStrategy instance = clazz.getDeclaredConstructor().newInstance();
                strategies.put(instance.getType(), instance);
            } catch (Exception e) {
                throw new RuntimeException("Cannot instantiate " + clazz, e);
            }
        }
    }

    public ValidationStrategy get(ValidationType type) {
        return strategies.get(type);
    }
}

