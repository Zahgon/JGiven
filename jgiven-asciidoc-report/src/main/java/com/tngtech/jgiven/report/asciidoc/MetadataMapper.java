package com.tngtech.jgiven.report.asciidoc;

import com.tngtech.jgiven.report.model.ExecutionStatus;
import com.tngtech.jgiven.report.model.StepStatus;
import java.time.Duration;

final class MetadataMapper {

    private static final String ICON_CHECK_MARK = "icon:check-square[role=green]";

    private static final String ICON_EXCLAMATION_MARK = "icon:exclamation-circle[role=red]";

    private static final String ICON_BANNED = "icon:ban[role=silver]";

    private static final String ICON_TIMES_CIRCLE = "icon:times-circle[role=gray]";

    private static final String ICON_STEP_FORWARD = "icon:step-forward[role=silver]";

    private static final int NANOSECONDS_PER_MILLISECOND = 1000000;

    private MetadataMapper() {
        // static helper class not intended to be instantiated
    }

    static String toAsciiDocTagStart(ExecutionStatus executionStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String toAsciiDocTagEnd(ExecutionStatus executionStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String toAsciiDocTagName(final ExecutionStatus executionStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String toHumanReadableStatus(final ExecutionStatus executionStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String toHumanReadableStatus(final StepStatus stepStatus) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String toHumanReadableScenarioDuration(final long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String toHumanReadableStepDuration(final long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String toHumanReadableDuration(final long nanos) {
        final Duration duration = Duration.ofNanos(nanos);
        final String millisFragment = duration.getNano() / NANOSECONDS_PER_MILLISECOND + "ms";
        final long seconds = duration.getSeconds();
        final String secondsFragment = seconds > 0 ? seconds + "s " : "";
        return secondsFragment + millisFragment;
    }
}
