
package com.minibank.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    void createsMoney() {
        Money money = Money.of("250.00", "USD");

        assertEquals(new BigDecimal("250.00"), money.amount());
        assertEquals(Currency.getInstance("USD"), money.currency());
    }

    @Test
    void addsMoney() {
        Money first = Money.of("100.00", "USD");
        Money second = Money.of("50.00", "USD");

        Money result = first.plus(second);

        assertEquals(new BigDecimal("150.00"), result.amount());
        assertEquals(new BigDecimal("100.00"), first.amount());
    }

    @Test
    void subtractsMoney() {
        Money first = Money.of("100.00", "USD");
        Money second = Money.of("30.00", "USD");

        Money result = first.minus(second);

        assertEquals(new BigDecimal("70.00"), result.amount());
    }

    @Test
    void negatesMoney() {
        Money money = Money.of("100.00", "USD");

        assertEquals(
                new BigDecimal("-100.00"),
                money.negate().amount()
        );
    }

    @Test
    void rejectsDifferentCurrencies() {
        Money usd = Money.of("100.00", "USD");
        Money eur = Money.of("50.00", "EUR");

        assertThrows(CurrencyMismatchException.class,
                () -> usd.plus(eur));

        assertThrows(CurrencyMismatchException.class,
                () -> usd.minus(eur));
    }

    @Test
    void rejectsExcessiveScale() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Money.of("1.005", "USD")
        );

        assertEquals(
                "scale 3 exceeds 2 for USD",
                exception.getMessage()
        );
    }

    @Test
    void formatsMoney() {
        Money money = Money.of("250.0", "USD");

        assertEquals("USD 250.00", money.toString());
        assertEquals(1, money.amount().scale());
    }

    @Test
    void createsZeroMoney() {
        Money money = Money.zero(Currency.getInstance("USD"));

        assertTrue(money.isZero());
        assertEquals("USD 0.00", money.toString());
    }

    @Test
    void identifiesMoneySign() {
        assertTrue(Money.of("-100", "USD").isNegative());
        assertTrue(Money.of("100", "USD").isPositive());
        assertTrue(Money.of("0", "USD").isZero());
    }

    @Test
    void rejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class,
                () -> Money.of(null, "USD"));

        assertThrows(IllegalArgumentException.class,
                () -> Money.of("", "USD"));

        assertThrows(IllegalArgumentException.class,
                () -> Money.of("100", null));

        assertThrows(IllegalArgumentException.class,
                () -> Money.of("100", " "));
    }
}
