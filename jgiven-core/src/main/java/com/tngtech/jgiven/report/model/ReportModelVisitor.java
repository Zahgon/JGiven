package com.tngtech.jgiven.report.model;

public class ReportModelVisitor {

    public void visit(ReportModel reportModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visit(ScenarioModel scenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visit(ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visit(StepModel stepModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitEnd(ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitEnd(ScenarioModel scenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitEnd(ReportModel testCaseModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
