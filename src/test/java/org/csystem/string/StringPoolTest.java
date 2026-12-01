package org.csystem.string;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringPoolTest {

    @Test
    void testStringPool() {
        String s1 = "java";
        String s2 = "java";
        String s3 = new String("java");


        assertSame(s1,s2);
        assertNotSame(s1,s3);
        assertEquals(s1,s3);
    }
}
