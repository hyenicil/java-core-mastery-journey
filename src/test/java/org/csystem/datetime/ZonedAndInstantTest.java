package org.csystem.datetime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ZonedAndInstantTest {


    @Test
    @DisplayName("Zone and Instant tsetleri")
    void testZonedDateAndInstant() {

        Instant instant = Instant.parse("2026-12-21T05:45:00Z");
        ZonedDateTime istanbulTime = instant.atZone(ZoneId.of("Europe/Istanbul"));
        ZonedDateTime zonedDateTime = instant.atZone(ZoneId.of("UTC"));

        assertEquals(8, istanbulTime.getHour());
        assertEquals(5, zonedDateTime.getHour());
        assertEquals(istanbulTime.toInstant(), zonedDateTime.toInstant());
    }
}
