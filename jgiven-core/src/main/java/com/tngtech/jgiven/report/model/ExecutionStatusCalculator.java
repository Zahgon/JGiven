package com.tngtech.jgiven.report.model;

final class ExecutionStatusCalculator extends ReportModelVisitor {

    private int failedCount;

    private int pendingCount;

    private int totalCount;

    private ExecutionStatus status;

    @Override
    public void visit(StepModel stepModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionStatus executionStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
