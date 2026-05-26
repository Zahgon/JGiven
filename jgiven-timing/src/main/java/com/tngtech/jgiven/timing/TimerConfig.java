package com.tngtech.jgiven.timing;

/**
 * Helper class for managing the timers for each individual thread.
 */
public class TimerConfig {

    private static final ThreadLocal<Timer> currentThreadTimer = new ThreadLocal<>();

    /**
     * Method for creating and returning a Timer object associated with the current thread.
     */
    protected static Timer getTimer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void resetTimer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
