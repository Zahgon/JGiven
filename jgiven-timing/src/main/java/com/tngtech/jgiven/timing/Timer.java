package com.tngtech.jgiven.timing;

import com.google.common.base.Stopwatch;
import java.util.concurrent.TimeUnit;

/**
 * A wrapper class for a timer.
 */
public class Timer {

    private Stopwatch timer;

    private boolean isTimerStarted = false;

    void setTimer(Stopwatch givenStopwatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean getIsTimerStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long elapsed(TimeUnit givenTimeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
