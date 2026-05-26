package com.tngtech.jgiven.timing;

import com.google.common.annotations.VisibleForTesting;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for doing operations on a given Timer.
 */
public class TimerHandler {

    @VisibleForTesting
    static final String TIMER_STARTED_MESSAGE = "The timer has been started";

    @VisibleForTesting
    static final String TIMER_STOPPED_MESSAGE = "The current test took {} {} to execute";

    protected static Logger timingLogger = LoggerFactory.getLogger(TimerHandler.class);

    protected static void startTimer(Timer currentTimer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void stopAndPrintTimer(Timer currentTimer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void setLogger(Logger givenLogger) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
