package com.tngtech.jgiven.report.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Calculates a table representation for all cases of a scenario.
 */
public class CasesTableCalculator {

    /**
     * Collect cases form this scenario.
     *
     * @param scenario the scenario to be analyzed
     * @return the table representation for all cases
     */
    public CasesTable collectCases(final ScenarioModel scenario) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class CasesTableVisitor extends ReportModelVisitor {

        private final List<String> placeholders = new ArrayList<>();

        private boolean withDescriptions = false;

        private final List<CasesTable.CaseRow> caseRows = new ArrayList<>();

        @Override
        public void visit(final ScenarioModel scenarioModel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void visit(final ScenarioCaseModel scenarioCase) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CasesTable getTable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
