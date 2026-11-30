package org.csystem.numeric;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PrecisionTest {

    @Test
    @DisplayName("IEEE 754: 0.1 + 0.2 asla 0.3 etmez!")
    void testDoublePrecisionProblem() {
        double a = 0.1;
        double b = 0.2;
        double sum = a + b;
        System.out.println("0.1 + 0.2 sonucu: " + sum);
        assertNotEquals(0.3, sum);
    }

    @Test
    @DisplayName("BigDecimal: Finansal hesaplamalarda doğru sonuç")
    void testBigDecimalSolution() {
        BigDecimal a   = new BigDecimal("0.1");
        BigDecimal b   = new BigDecimal("0.2");
        BigDecimal sum = a.add(b);
        System.out.println("BigDecimal sonucu: " + sum);
        assertEquals(new BigDecimal("0.3"), sum);
    }
}