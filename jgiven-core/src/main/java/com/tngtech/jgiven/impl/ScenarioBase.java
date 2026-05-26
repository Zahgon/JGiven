package com.tngtech.jgiven.impl;

import java.lang.reflect.Method;
import java.util.List;
import com.tngtech.jgiven.impl.util.AssertionUtil;
import com.tngtech.jgiven.integration.CanWire;
import com.tngtech.jgiven.report.model.NamedArgument;
import com.tngtech.jgiven.report.model.ReportModel;
import com.tngtech.jgiven.report.model.ScenarioCaseModel;
import com.tngtech.jgiven.report.model.ScenarioModel;

/**
 * Base class for a Scenario.
 * <p>
 * Before a Scenario can be used it must be properly configured. After the configuration phase
 * {@link #startScenario} must be called in order to execute the scenario. Once started a scenario
 * cannot be reconfigured.
 * <p>
 * {@link #initialize} should be overridden by subclasses to apply their own configuration to the scenario.
 */
public class ScenarioBase {

    protected ScenarioExecutor executor = new ScenarioExecutor();

    protected final ScenarioModelBuilder modelBuilder = new ScenarioModelBuilder();

    private boolean initialized = false;

    public ScenarioBase() {
    }

    public void setModel(ReportModel reportModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScenarioModel getScenarioModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScenarioCaseModel getScenarioCaseModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReportModel getModel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T addStage(Class<T> stepsClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finishes the scenario.
     *
     * @throws Throwable in case some exception has been thrown during the execution of the scenario
     */
    public void finished() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void aborted(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScenarioExecutor getExecutor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutor(ScenarioExecutor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void wireSteps(CanWire canWire) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScenarioBase startScenario(Class<?> testClass, Method method, List<NamedArgument> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScenarioBase startScenario(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void performInitialization() {
        if (modelBuilder == null) {
            throw new IllegalStateException("modelBuilder must be set before Scenario can be initalized.");
        }
        if (!initialized) {
            executor.setListener(modelBuilder);
            initialize();
            initialized = true;
        }
    }

    protected void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void assertNotInitialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a new section to the scenario
     * <h1>EXPERIMENTAL FEATURE</h1>
     * This is an experimental feature. It might change in the future.
     * If you have any feedback regarding this feature, please let us know
     * by creating an issue at https://github.com/TNG/JGiven/issues
     * @param sectionTitle the title of the section
     * @since 0.11.0
     */
    public void section(String sectionTitle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStageCreator(StageCreator stageCreator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStageClassCreator(StageClassCreator stageClassCreator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
