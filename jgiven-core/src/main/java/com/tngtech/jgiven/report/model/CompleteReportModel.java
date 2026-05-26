package com.tngtech.jgiven.report.model;

import java.util.List;
import java.util.Map;
import java.util.Set;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;

/**
 * Represents the complete report model of all report files.
 */
public class CompleteReportModel {

    protected final List<ReportModelFile> models = Lists.newArrayList();

    protected final Map<Tag, List<ScenarioModel>> tagMap = Maps.newHashMap();

    protected final Map<ReportModelFile, ReportStatistics> statisticsMap = Maps.newHashMap();

    protected ReportStatistics totalStatistics = new ReportStatistics();

    protected final List<ScenarioModel> failedScenarios = Lists.newArrayList();

    protected final List<ScenarioModel> pendingScenarios = Lists.newArrayList();

    protected final List<ScenarioModel> allScenarios = Lists.newArrayList();

    protected final Map<String, Tag> tagIdMap = Maps.newLinkedHashMap();

    public void addModelFile(ReportModelFile modelFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addToMap(Tag tag, ScenarioModel scenario) {
        List<ScenarioModel> list = tagMap.computeIfAbsent(tag, k -> Lists.newArrayList());
        list.add(scenario);
    }

    public List<ScenarioModel> getFailedScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ScenarioModel> getPendingScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ScenarioModel> getAllScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReportStatistics getTotalStatistics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReportStatistics getStatistics(ReportModelFile reportModelFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Tag> getAllTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ScenarioModel> getScenariosByTag(Tag tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ReportModelFile> getAllReportModels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Tag> getTagIdMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
