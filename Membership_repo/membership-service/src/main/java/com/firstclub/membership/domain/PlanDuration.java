package com.firstclub.membership.domain;

import java.time.Instant;
import java.time.Period;
import java.time.ZoneOffset;

public enum PlanDuration {
    MONTHLY(Period.ofMonths(1)),
    QUARTERLY(Period.ofMonths(3)),
    YEARLY(Period.ofYears(1));

    private final Period period;

    PlanDuration(Period period) {
        this.period = period;
    }

    public Period getPeriod() {
        return period;
    }

    /** Adds this plan length to {@code start}. Uses UTC calendar dates (Instant cannot add years/months directly). */
    public Instant addTo(Instant start) {
        return start.atZone(ZoneOffset.UTC).plus(period).toInstant();
    }
}
