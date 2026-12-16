
package com.minibank.domain;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MoneyEqualityTest {

    @Test
    void equalAmountsWithDifferentScales() {
        Money first = Money.of("10.0", "USD");
        Money second = Money.of("10.00", "USD");

        assertEquals(first, second);
        assertEquals(second, first);
    }

    @Test
    void differentCurrenciesAreNotEqual() {
        Money usd = Money.of("10.00", "USD");
        Money eur = Money.of("10.00", "EUR");

        assertNotEquals(usd, eur);
    }

    @Test
    void differentAmountsAreNotEqual() {
        Money first = Money.of("10.00", "USD");
        Money second = Money.of("20.00", "USD");

        assertNotEquals(first, second);
    }

    @Test
    void equalMoneyHasSameHashCode() {
        Money first = Money.of("10.0", "USD");
        Money second = Money.of("10.00", "USD");

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void equivalentMoneyWorksAsHashMapKey() {
        Map<Money, String> payments = new HashMap<>();

        // Store a payment using one decimal representation.
        payments.put(Money.of("10.0", "USD"), "Payment");

        // Retrieve it using an equivalent monetary value.
        assertEquals("Payment",
                payments.get(Money.of("10.00", "USD")));
    }
}
