
package com.minibank.domain;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

// Immutable value object representing a monetary amount and its currency.
public final class Money {

    private final BigDecimal amount;
    private final Currency currency;

    // Private constructor ensures Money is created through controlled methods.
    private Money(BigDecimal amount, Currency currency) {
        int digits = currency.getDefaultFractionDigits();

        // Reject currencies without defined fraction digits.
        if (digits < 0) {
            throw new IllegalArgumentException("Unsupported currency");
        }

        // Reject excessive decimal precision instead of silently rounding.
        if (amount.scale() > digits) {
            throw new IllegalArgumentException(
                    "scale " + amount.scale() + " exceeds "
                            + digits + " for " + currency.getCurrencyCode()
            );
        }

        this.amount = amount;
        this.currency = currency;
    }

    // Factory method that validates input and creates a Money object.
    public static Money of(String amount, String currencyCode) {
        if (amount == null || amount.isBlank()
                || currencyCode == null || currencyCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Amount and currency are required"
            );
        }

        return new Money(
                new BigDecimal(amount),
                Currency.getInstance(currencyCode)
        );
    }

    // Creates a zero monetary value for the specified currency.
    public static Money zero(Currency currency) {
        if (currency == null) {
            throw new IllegalArgumentException("Currency is required");
        }

        return new Money(BigDecimal.ZERO, currency);
    }

    // Returns the stored monetary amount without modifying it.
    public BigDecimal amount() {
        return amount;
    }

    // Returns the currency associated with this monetary amount.
    public Currency currency() {
        return currency;
    }

    // Adds two amounts of the same currency and returns a new Money object.
    public Money plus(Money other) {
        requireSameCurrency(other);
        return new Money(amount.add(other.amount), currency);
    }

    // Subtracts two amounts of the same currency and returns a new Money object.
    public Money minus(Money other) {
        requireSameCurrency(other);
        return new Money(amount.subtract(other.amount), currency);
    }

    // Reverses the sign of the amount without modifying the original object.
    public Money negate() {
        return new Money(amount.negate(), currency);
    }

    // Checks whether the amount is below zero.
    public boolean isNegative() {
        return amount.signum() < 0;
    }

    // Checks whether the amount is numerically equal to zero.
    public boolean isZero() {
        return amount.signum() == 0;
    }

    // Checks whether the amount is above zero.
    public boolean isPositive() {
        return amount.signum() > 0;
    }

    // Prevents arithmetic between incompatible currencies.
    private void requireSameCurrency(Money other) {
        if (other == null) {
            throw new IllegalArgumentException("Money is required");
        }

        if (!currency.equals(other.currency)) {
            throw new CurrencyMismatchException(
                    "Cannot combine " + currency.getCurrencyCode()
                            + " with " + other.currency.getCurrencyCode()
            );
        }
    }

    // Formats the amount using the currency's fraction digits for display only.
    @Override
    public String toString() {
        return currency.getCurrencyCode() + " "
                + amount.setScale(currency.getDefaultFractionDigits())
                .toPlainString();
    }

    // ADDED: Compare currency and numerical amount regardless of decimal scale.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Money other)) {
            return false;
        }

        return currency.equals(other.currency)
                && amount.compareTo(other.amount) == 0;
    }

    // ADDED: Normalize decimal scale to maintain the equals/hashCode contract.
    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), currency);
    }
}
