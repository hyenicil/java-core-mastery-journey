package org.csystem.time;

import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeMeasurementTest {

    @Test
    void testNanoTimeMonotonicMeasurement() throws InterruptedException {
        long startNanos = System.nanoTime();
        Thread.sleep(5);
        long endNanos = System.nanoTime();
        long elapsedNanos  = endNanos - startNanos;
        long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(elapsedNanos);


        assertTrue(elapsedNanos > 0, "Elapsed nanoseconds must be positive:" + elapsedNanos);
        System.out.println(elapsedNanos + ":" + elapsedMillis);
        assertTrue(elapsedMillis >= 4, "Should measure at least ~15ms (allowing timer jitter):" + elapsedMillis);
    }


    @Test

    void testNanoTimeSubMillisecondResolution() {
        long startNanos = System.nanoTime();
        long sum = 0 ;

        for(int i = 0; i< 1_000; i++)
        {
            sum+=i;
        }

        long endNanos  = System.nanoTime();

        long elapsedNanos = endNanos - startNanos;

        assertTrue(sum > 0);
        System.out.println(elapsedNanos);
        assertTrue(elapsedNanos >= 0,"nanoTime is monotonic and never goes backwards: " + elapsedNanos);
    }

}
