package org.csystem.string;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PassByValueTest {

    static void degistir(int x, StringBuilder sb1, StringBuilder sb2) {
        x = 99;
        sb1.append("!");
        sb2 = new StringBuilder("yeni");
    }

    @Test
    void testPassByValue(){
        int a = 10;
        StringBuilder b1 = new StringBuilder("merhaba");
        StringBuilder b2 = new StringBuilder("merhaba");
        degistir(a, b1, b2);

        assertEquals(10, a);
        assertEquals("merhaba!", b1.toString());
        assertNotEquals("yeni", b2.toString());
        assertEquals("merhaba", b2.toString());
    }
}
