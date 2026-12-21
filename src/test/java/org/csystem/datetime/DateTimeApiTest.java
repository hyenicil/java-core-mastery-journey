package org.csystem.datetime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;

import static org.junit.jupiter.api.Assertions.*;

class DateTimeApiTest {

    @Test
    @DisplayName("Aylar esit mi?")
    void dateEquals() {
        assertEquals (LocalDate.of(2026,Month.DECEMBER, 20), LocalDate.of(2026,12,20));
    }

    @Test
    @DisplayName("PlusDay atamasi")
    void datePlusEquals() {
        LocalDate date = LocalDate.of(2026,Month.DECEMBER, 20);
        date.plusDays(10);
        LocalDate newDate = date.plusDays(10);
        assertNotEquals (LocalDate.of(2026,12,30), date);
        assertEquals (date.plusDays(10), LocalDate.of(2026,12,30));
        assertNotSame(date, newDate);
    }



    @Test
    @DisplayName("saat ve tarih atamasi")
    void dateAndHourEquals() {
        LocalDateTime dateTime = LocalDateTime.of(2026, 12, 20, 20, 45);

        assertEquals (2026, dateTime.getYear());
        assertEquals (dateTime.getMonth(),Month.DECEMBER);
        assertEquals (dateTime.getMonthValue(),12);
        assertEquals (dateTime.getDayOfMonth(),20);
        assertEquals (dateTime.getHour(), 20);
        assertEquals (dateTime.getMinute(), 45);
    }
}
