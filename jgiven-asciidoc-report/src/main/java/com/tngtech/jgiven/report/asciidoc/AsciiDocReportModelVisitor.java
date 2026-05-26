package com.tngtech.jgiven.report.asciidoc;

import com.tngtech.jgiven.report.ReportBlockConverter;
import com.tngtech.jgiven.report.model.CasesTable;
import com.tngtech.jgiven.report.model.CasesTableCalculator;
import com.tngtech.jgiven.report.model.ExecutionStatus;
import com.tngtech.jgiven.report.model.ReportModel;
import com.tngtech.jgiven.report.model.ReportModelVisitor;
import com.tngtech.jgiven.report.model.ReportStatistics;
import com.tngtech.jgiven.report.model.ScenarioCaseModel;
import com.tngtech.jgiven.report.model.ScenarioModel;
import com.tngtech.jgiven.report.model.StepModel;
import com.tngtech.jgiven.report.model.Tag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class AsciiDocReportModelVisitor extends ReportModelVisitor {

    private final ReportBlockConverter blockConverter;

    private final List<String> asciiDocBlocks;

    private final ReportStatistics featureStatistics;

    private final CasesTableCalculator tableCalculator;

    private Map<String, Tag> featureTagMap;

    private boolean scenarioHasDataTable;

    private boolean skipCurrentCase;

    private boolean caseIsUnsuccessful;

    private String currentSectionTitle;

    private boolean scenarioHasMultipleCases;

    private boolean isFirstStepInCase;

    public AsciiDocReportModelVisitor(final ReportBlockConverter blockConverter, final ReportStatistics featureStatistics) {
        this.blockConverter = blockConverter;
        this.asciiDocBlocks = new ArrayList<>();
        this.featureStatistics = featureStatistics;
        this.tableCalculator = new CasesTableCalculator();
    }

    @Override
    public void visit(final ReportModel reportModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ScenarioModel scenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(final StepModel stepModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visitEnd(final ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visitEnd(final ScenarioModel scenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
