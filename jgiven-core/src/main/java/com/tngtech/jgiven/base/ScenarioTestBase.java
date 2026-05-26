package com.tngtech.jgiven.base;

import com.google.common.reflect.TypeToken;
import com.tngtech.jgiven.impl.Scenario;
import com.tngtech.jgiven.impl.ScenarioBase;
import com.tngtech.jgiven.integration.CanWire;
import java.util.concurrent.Callable;

/**
 * Base class for Scenario tests.
 * This class is typically not directly used by end users,
 * but instead test-framework-specific classes for JUnit or TestNG
 */
public abstract class ScenarioTestBase<GIVEN, WHEN, THEN> {

    @SuppressWarnings({ "serial", "unchecked" })
    protected Scenario<GIVEN, WHEN, THEN> createScenario() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GIVEN given() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WHEN when() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public THEN then() {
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

    public void wireSteps(CanWire canWire) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a new stage class to the scenario.
     * @param stageClass the class with the step definitions
     * @return a new instance of the given class enhanced by JGiven
     */
    public <T> T addStage(Class<T> stageClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the scenario associated with this test
     */
    public abstract Scenario<GIVEN, WHEN, THEN> getScenario();

    public Scenario<GIVEN, WHEN, THEN> createNewScenario() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
