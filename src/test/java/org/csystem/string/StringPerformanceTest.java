package org.csystem.string;

import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

class StringPerformanceTest {

    public final static int NUMBER_SAYAC = 20000;
    @Test
    void testStringPerformance() {
        long startStringNanoTime = getNanoTimes();
        String s ="" ;
        for (int i = 0; i <= NUMBER_SAYAC; i++) {
            s +="a";
        }
        long endStringNanoTime = getNanoTimes();

        long startStringBuilderNanoTime = getNanoTimes();
        StringBuilder sb = new StringBuilder() ;
        for (int i = 0; i <= NUMBER_SAYAC; i++) {
            sb.append("a");
        }
        long endStringBuilderNanoTime = getNanoTimes();

        long elapsedStringNanos = endStringNanoTime - startStringNanoTime;
        long elapsedStringBuilderNanos = endStringBuilderNanoTime - startStringBuilderNanoTime;
        System.out.println(elapsedStringNanos +  " vs " + elapsedStringBuilderNanos);
        System.out.println(TimeUnit.NANOSECONDS.toMillis(elapsedStringNanos) +  " vs " + TimeUnit.NANOSECONDS.toMillis(elapsedStringBuilderNanos));

        assertTrue(elapsedStringBuilderNanos< elapsedStringNanos);
    }

    long getNanoTimes() {
        return System.nanoTime();
    }

}
