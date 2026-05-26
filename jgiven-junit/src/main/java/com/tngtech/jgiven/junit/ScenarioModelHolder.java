package com.tngtech.jgiven.junit;

import java.util.Map;
import com.google.common.collect.Maps;
import com.tngtech.jgiven.report.model.ReportModel;

/**
 * Holds report models mapped by test class names.
 * This class is a singleton and thread-safe
 */
public class ScenarioModelHolder {

    private final static ScenarioModelHolder instance = new ScenarioModelHolder();

    private final Map<String, ReportModel> reportModels = Maps.newHashMap();

    public static ScenarioModelHolder getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link com.tngtech.jgiven.report.model.ReportModel} for the given test class.
     * If there is no report model yet, creates a new one.
     *
     * @param testClass the test class to get the report model for
     * @return the report model for the given test class
     */
    public ReportModel getReportModel(Class<?> testClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link com.tngtech.jgiven.report.model.ReportModel} for the given test class and removes it.
     */
    public ReportModel getAndRemoveReportModel(Class<?> testClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
