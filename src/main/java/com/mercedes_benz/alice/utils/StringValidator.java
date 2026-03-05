package com.mercedes_benz.alice.utils;

import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

@Component
public class StringValidator {

    /**
     * Validates if a string value obtained from a property accessor is not null, empty, or just whitespace.
     * Throws IllegalStateException if validation fails.
     *
     * @param valueSupplier The supplier function that provides the string value
     * @param propertyPath The property path for error message (e.g., "beansConfiguration.getAliceVariables().getAliceAccessUrl()")
     * @return The non-null, non-empty, non-blank string value
     * @throws IllegalStateException if the string is null, empty, or just whitespace
     */
    public String validateRequired(Supplier<String> valueSupplier, String propertyPath) {
        String value = valueSupplier.get();
        if (value == null) {
            throw new IllegalStateException("Required property '" + propertyPath + "' is null");
        }
        if (value.trim().isEmpty()) {
            throw new IllegalStateException("Required property '" + propertyPath + "' is empty or contains only whitespace");
        }
        return value;
    }

    /**
     * Safely navigates through a potentially null object hierarchy and validates the final string value.
     * Throws IllegalStateException if validation fails at any point.
     *
     * @param <T> Type of the initial object
     * @param initialObject The initial object in the chain (e.g., beansConfiguration)
     * @param accessor A function that accesses the property from the initial object
     * @param propertyPath The property path for error message
     * @return The non-null, non-empty, non-blank string value
     * @throws IllegalStateException if any object in the chain is null or the final string is empty or just whitespace
     */
    public <T> String validateChain(T initialObject, Function<T, String> accessor, String propertyPath) {
        if (initialObject == null) {
            throw new IllegalStateException("Initial object in property chain '" + propertyPath + "' is null");
        }
        String value = accessor.apply(initialObject);
        if (value == null) {
            throw new IllegalStateException("Required property '" + propertyPath + "' is null");
        }
        if (value.trim().isEmpty()) {
            throw new IllegalStateException("Required property '" + propertyPath + "' is empty or contains only whitespace");
        }
        return value;
    }

    /**
     * Returns an Optional containing the string value if it's not blank, or an empty Optional otherwise.
     *
     * @param valueSupplier The supplier function that provides the string value
     * @return An Optional containing the string value if it's not blank, or an empty Optional
     */
    public Optional<String> optionalString(Supplier<String> valueSupplier) {
        String value = valueSupplier.get();
        return (value != null && !value.trim().isEmpty()) ? Optional.of(value) : Optional.empty();
    }
}
