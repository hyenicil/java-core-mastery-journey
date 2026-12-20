package org.csystem.numeric;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IntegerCacheTest {


    @Test
    @DisplayName("Integer cache (-128..127)")
    void testIntegerCache() {
        Integer a = 127;
        Integer b = 127;

        Integer x = 128;
        Integer y = 128;

        assertSame(a, b);
        assertNotSame(x, y);
        assertEquals(x,y);
    }

    @Test
    @DisplayName("Long cache (-128..127)")
    void testLongCache() {
        Long a = 127L;
        Long b = 127L;

        Long x = 128L;
        Long y = 128L;

        assertSame(a, b);
        assertNotSame(x, y);
        assertEquals(x,y);
    }


    @Test
    @DisplayName("Float has no wrapper cache")
    void testFloatCache() {
        Float a = 127F;
        Float b = 127F;

        Float x = 128F;
        Float y = 128F;

        assertNotSame(a, b);
        assertNotSame(x, y);
        assertEquals(x,y);
    }
}
