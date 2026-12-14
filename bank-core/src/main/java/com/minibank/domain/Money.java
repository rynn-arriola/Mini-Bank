
package com.minibank.domain;

import java.math.BigDecimal;
import java.util.Currency;

public final class Money {

    private final BigDecimal amount;
    private final Currency currency;

    private Money(BigDecimal amount, Currency currency) {
        int digits = currency.getDefaultFractionDigits();

        if (digits < 0) {
            throw new IllegalArgumentException("Unsupported currency");
        }

        if (amount.scale() > digits) {
            throw new IllegalArgumentException(
                    "scale " + amount.scale() + " exceeds "
                            + digits + " for " + currency.getCurrencyCode()
            );
        }

        this.amount = amount;
        this.currency = currency;
    }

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

    public static Money zero(Currency currency) {
        if (currency == null) {
            throw new IllegalArgumentException("Currency is required");
        }

        return new Money(BigDecimal.ZERO, currency);
    }

    public BigDecimal amount() {
        return amount;
    }

    public Currency currency() {
        return currency;
    }

    public Money plus(Money other) {
        requireSameCurrency(other);
        return new Money(amount.add(other.amount), currency);
    }

    public Money minus(Money other) {
        requireSameCurrency(other);
        return new Money(amount.subtract(other.amount), currency);
    }

    public Money negate() {
        return new Money(amount.negate(), currency);
    }

    public boolean isNegative() {
        return amount.signum() < 0;
    }

    public boolean isZero() {
        return amount.signum() == 0;
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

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

    @Override
    public String toString() {
        return currency.getCurrencyCode() + " "
                + amount.setScale(currency.getDefaultFractionDigits())
                .toPlainString();
    }
}
