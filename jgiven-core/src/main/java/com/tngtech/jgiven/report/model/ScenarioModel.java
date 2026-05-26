package com.tngtech.jgiven.report.model;

import java.util.*;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;

public class ScenarioModel {

    private String className;

    private String testMethodName;

    private String description;

    private String extendedDescription;

    /**
     * A list of tag ids
     */
    private Set<String> tagIds = Sets.newLinkedHashSet();

    private final List<String> explicitParameters = Lists.newArrayList();

    private final List<String> derivedParameters = Lists.newArrayList();

    private final List<ScenarioCaseModel> scenarioCases = Lists.newArrayList();

    private boolean casesAsTable;

    private long durationInNanos;

    private ExecutionStatus executionStatus;

    public ScenarioModel() {
    }

    /**
     * Shallow copy a scenario model.
     */
    public ScenarioModel(ScenarioModel scenarioModel) {
        this.className = scenarioModel.className;
        this.testMethodName = scenarioModel.testMethodName;
        this.description = scenarioModel.description;
        this.extendedDescription = scenarioModel.extendedDescription;
        this.tagIds.addAll(scenarioModel.tagIds);
        this.explicitParameters.addAll(scenarioModel.explicitParameters);
        this.scenarioCases.addAll(scenarioModel.scenarioCases);
        this.casesAsTable = scenarioModel.casesAsTable;
        this.durationInNanos = scenarioModel.durationInNanos;
        this.executionStatus = scenarioModel.executionStatus;
    }

    public void accept(ReportModelVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addCase(ScenarioCaseModel scenarioCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionStatus getExecutionStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ExecutionStatus calculateExecutionStatus() {
        for (ScenarioCaseModel caseModel : getScenarioCases()) {
            ExecutionStatus caseStatus = caseModel.getExecutionStatus();
            if (caseStatus != ExecutionStatus.SUCCESS) {
                return caseStatus;
            }
        }
        return ExecutionStatus.SUCCESS;
    }

    public ScenarioCaseModel getCase(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addTag(Tag tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTags(List<Tag> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addParameterNames(String... params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void setExplicitParameters(List<String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getExplicitParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ScenarioCaseModel> getScenarioCases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getTagIds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCasesAsTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCasesAsTable(boolean casesAsTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clearCases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDurationInNanos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDurationInNanos(long durationInNanos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDurationInNanos(long durationInNanosDelta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDerivedParameters(Collection<String> parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDerivedParameter(String parameterName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getDerivedParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClassName(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTestMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTestMethodName(String testMethodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTagIds(Set<String> tagIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExtendedDescription(String extendedDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExtendedDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
