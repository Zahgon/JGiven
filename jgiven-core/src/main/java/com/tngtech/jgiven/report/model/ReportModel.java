package com.tngtech.jgiven.report.model;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.tngtech.jgiven.annotation.As;
import com.tngtech.jgiven.annotation.AsProvider;
import com.tngtech.jgiven.annotation.Description;
import com.tngtech.jgiven.config.ConfigurationUtil;
import com.tngtech.jgiven.impl.util.AssertionUtil;
import com.tngtech.jgiven.impl.util.ReflectionUtil;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ReportModel {

    /**
     * Full qualified name of the test class.
     */
    private String className;

    /**
     * An optional name to group scenarios
     */
    private String name;

    /**
     * An optional description of the test class.
     */
    private String description;

    private List<ScenarioModel> scenarios = Lists.newArrayList();

    private Map<String, Tag> tagMap = Maps.newLinkedHashMap();

    public void accept(ReportModelVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<ScenarioModel> sortByDescription() {
        List<ScenarioModel> sorted = Lists.newArrayList(getScenarios());
        sorted.sort(Comparator.comparing(self -> self.getDescription().toLowerCase()));
        return sorted;
    }

    public ScenarioModel getLastScenarioModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ScenarioModel> findScenarioModel(String scenarioDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StepModel getFirstStepModelOfLastScenario() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addScenarioModel(ScenarioModel currentScenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ScenarioModel copyModelToKeepOriginalIsolatedInItsThread(ScenarioModel currentScenarioModel) {
        return new ScenarioModel(currentScenarioModel);
    }

    public String getSimpleClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClassName(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ScenarioModel> getScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScenarios(List<ScenarioModel> scenarios) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ScenarioModel> getFailedScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ScenarioModel> getPendingScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ScenarioModel> getScenariosWithStatus(ExecutionStatus first, ExecutionStatus... rest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addTag(Tag tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addTags(Iterable<Tag> tags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized Tag getTagWithId(String tagId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized Map<String, Tag> getTagMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void setTagMap(Map<String, Tag> tagMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void addScenarioModelOrMergeWithExistingOne(ScenarioModel scenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public synchronized void setTestClass(Class<?> testClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
