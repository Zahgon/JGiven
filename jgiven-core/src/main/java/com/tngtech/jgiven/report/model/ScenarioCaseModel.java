package com.tngtech.jgiven.report.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import com.google.common.collect.Lists;

public class ScenarioCaseModel {

    /**
     * The number of the case starting with 0
     */
    private int caseNr;

    /**
     * The steps of this case
     */
    private List<StepModel> steps = Lists.newArrayList();

    /**
     * The arguments that have been explicitly passed to a scenario test.
     * These arguments only appear in a report if there are multiple cases
     * and no data table could be written.
     */
    private List<String> explicitArguments = Lists.newArrayList();

    /**
     * Derived arguments are arguments that used as arguments to step methods.
     * These need not to be the same as the explicit arguments.
     * However, typically they are somehow derived from them.
     * For data tables only the derived arguments are used, because
     * these are the only visible arguments.
     */
    private List<String> derivedArguments = Lists.newArrayList();

    /**
     * The status of this case
     */
    private ExecutionStatus status;

    /**
     * An optional error message.
     * Can be {@code null}
     */
    private String errorMessage;

    /**
     * An optional stack trace if an exception was thrown.
     * Can be {@code null}
     */
    private List<String> stackTrace;

    /**
     * The total execution time of the whole case in nanoseconds.
     */
    private long durationInNanos;

    /**
     * An optional description of the case.
     * Can be {@code null}
     */
    private String description;

    public void accept(ReportModelVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitStepsRecursively(ReportModelVisitor visitor, List<StepModel> steps, int depth) {
        for (StepModel step : steps) {
            step.setDepth(depth);
            step.accept(visitor);
            if (!step.getNestedSteps().isEmpty()) {
                visitStepsRecursively(visitor, step.getNestedSteps(), depth + 1);
            }
        }
    }

    public void addExplicitArguments(String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExplicitArguments(List<String> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExplicitArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addStep(StepModel stepModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StepModel getStep(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<StepModel> getSteps() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDurationInNanos(long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDurationInNanos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionStatus getExecutionStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDerivedArguments(String... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getDerivedArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCaseNr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCaseNr(int caseNr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSteps(List<StepModel> steps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StepModel getFirstStep() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getStackTrace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStackTrace(List<String> stackTrace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getErrorMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatus(ExecutionStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setErrorMessage(String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDerivedArguments(List<String> derivedArguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
