package com.firstclub.membership.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlanDurationTest {

    @Test
    void yearlyAddsOneCalendarYearInUtc() {
        Instant start = Instant.parse("2024-01-15T10:00:00Z");
        Instant expires = PlanDuration.YEARLY.addTo(start);
        assertEquals(
                start.atZone(ZoneOffset.UTC).plusYears(1).toInstant(),
                expires);
    }

    @Test
    void monthlyAddsOneCalendarMonthInUtc() {
        Instant start = Instant.parse("2024-01-31T10:00:00Z");
        Instant expires = PlanDuration.MONTHLY.addTo(start);
        assertEquals(
                start.atZone(ZoneOffset.UTC).plusMonths(1).toInstant(),
                expires);
    }
}
