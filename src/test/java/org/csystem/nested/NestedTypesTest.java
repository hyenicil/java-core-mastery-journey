package org.csystem.nested;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NestedTypesTest {


    @Test
    void testLocalClassEffectivelyFinalCapture() {
        int factor = 10;
            class LocalCalculator {
                int calculate() {
                    return factor * 5;
                }
            }
        assertEquals(50, new LocalCalculator().calculate());

    }

    @Test
    void testStaticNestedAccessesPrivateStatic() {
        var nested = new Outer.StaticNested();
        assertEquals(42, nested.getSecret());
    }
}


class Outer {
    private static final int SECRET = 42;
    static class StaticNested {
        int getSecret() {
            return SECRET;
        }
    }
}

