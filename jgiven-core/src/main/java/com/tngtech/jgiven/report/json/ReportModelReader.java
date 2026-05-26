package com.tngtech.jgiven.report.json;

import com.tngtech.jgiven.exception.JGivenWrongUsageException;
import com.tngtech.jgiven.report.AbstractReportConfig;
import com.tngtech.jgiven.report.model.CompleteReportModel;
import com.tngtech.jgiven.report.model.ReportModel;
import com.tngtech.jgiven.report.model.ReportModelFile;
import com.tngtech.jgiven.report.model.ScenarioModel;
import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReportModelReader implements ReportModelFileHandler {

    private static final Logger log = LoggerFactory.getLogger(ReportModelReader.class);

    private final AbstractReportConfig config;

    private final CompleteReportModel completeModelReport = new CompleteReportModel();

    public ReportModelReader(AbstractReportConfig config) {
        this.config = config;
    }

    @SuppressWarnings("checkstyle:LineLength")
    public CompleteReportModel readDirectory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void handleReportModel(ReportModelFile modelFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void removeEmptyScenarios(ReportModel modelFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void removeEmptyCase(ScenarioModel scenarioModel) {
        scenarioModel.getScenarioCases().removeIf(theCase -> theCase.getSteps().isEmpty());
    }
}
