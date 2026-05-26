package com.tngtech.jgiven.report.model;

public enum InvocationMode {

    NORMAL, NESTED, FAILED, SKIPPED, PENDING;

    public StepStatus toStepStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
