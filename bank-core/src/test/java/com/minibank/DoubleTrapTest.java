package com.minibank;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class DoubleTrapTest {

    @Test
    void doublePrecisionTest() {
        double result = 0.1 + 0.2;
        assertNotEquals(0.3, result);
    }

    @Test
    void bigDecimalPrecisionTest() {
        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");
        BigDecimal result = a.add(b);

        assertEquals(0, result.compareTo(new BigDecimal("0.3")));
    }
}