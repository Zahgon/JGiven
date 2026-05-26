package com.tngtech.jgiven.impl;

/**
 * A default scenario implementation that takes three type arguments,
 * one for each stage.
 *
 * @param <GIVEN> the Given stage
 * @param <WHEN> then When stage
 * @param <THEN> then Then stage
 */
public class Scenario<GIVEN, WHEN, THEN> extends ScenarioBase {

    private GIVEN givenStage;

    private WHEN whenStage;

    private THEN thenStage;

    private final Class<GIVEN> givenClass;

    private final Class<WHEN> whenClass;

    private final Class<THEN> thenClass;

    private Scenario(Class<GIVEN> stageClass) {
        this.givenClass = stageClass;
        this.whenClass = null;
        this.thenClass = null;
    }

    public Scenario(Class<GIVEN> givenClass, Class<WHEN> whenClass, Class<THEN> thenClass) {
        this.givenClass = givenClass;
        this.whenClass = whenClass;
        this.thenClass = thenClass;
    }

    public GIVEN getGivenStage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WHEN getWhenStage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public THEN getThenStage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addIntroWord(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a scenario with 3 different steps classes.
     *
     * To share state between the different steps instances use the
     * {@link com.tngtech.jgiven.annotation.ScenarioState} annotation
     *
     * @param givenClass the Given steps class
     * @param whenClass the When steps class
     * @param thenClass the Then steps class
     * @return the new scenario
     */
    public static <GIVEN, WHEN, THEN> Scenario<GIVEN, WHEN, THEN> create(Class<GIVEN> givenClass, Class<WHEN> whenClass, Class<THEN> thenClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a scenario with a single steps class.
     * Only creates a single steps instance for all three step types,
     * so no {@link com.tngtech.jgiven.annotation.ScenarioState} annotations are needed
     * to share state between the different steps instances.
     *
     * @param stepsClass the class to use for given, when and then steps
     * @return the new scenario
     */
    public static <STEPS> Scenario<STEPS, STEPS, STEPS> create(Class<STEPS> stepsClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Describes the scenario. Must be called before any step invocation.
     * @param description the description
     * @return this for a fluent interface
     */
    @Override
    public Scenario<GIVEN, WHEN, THEN> startScenario(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Alias for {@link #startScenario(String)}.
     */
    public Scenario<GIVEN, WHEN, THEN> as(String description) {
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

    public GIVEN given(String translatedGiven) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WHEN when(String translatedWhen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public THEN then(String translatedThen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
