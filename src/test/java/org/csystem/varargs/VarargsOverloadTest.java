package org.csystem.varargs;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VarargsOverloadTest {

    public static class OverloadSample {
        public static String foo(long a) {return "long";}
        public static String foo(int... a) {return "int...";}
        public static String foo(long... a) {return "long...";}
        public static String bar(long... a) {return "long...";}
        public static String bar(int... a) {return "int...";}
    }



    @Test
    @DisplayName("Widening primitive beats varargs (Phase 1 vs Phase 3)")
    void testWideningBeatsVarargs() {
        assertEquals("long", OverloadSample.foo(10));
    }


    @Test
    @DisplayName("Exact type varargs beats widened varargs in Phase 3")
    void testExactVarargsWidenedVarargs() {
        assertEquals("int...", OverloadSample.bar(10));
    }
}
