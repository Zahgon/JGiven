package com.tngtech.jgiven.report.model;

public class StatisticsCalculator {

    public ReportStatistics getStatistics(ReportModel model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class StatisticsVisitor extends ReportModelVisitor {

        final ReportStatistics statistics;

        public StatisticsVisitor(ReportStatistics statistics) {
            this.statistics = statistics;
        }

        @Override
        public void visit(ReportModel reportModel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void visit(ScenarioModel scenarioModel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void visit(ScenarioCaseModel scenarioCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void visit(StepModel stepModel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
