package com.tngtech.jgiven.impl;

public class ScenarioHolder {

    private final ThreadLocal<ScenarioBase> scenario = new ThreadLocal<ScenarioBase>();

    private static final ScenarioHolder INSTANCE = new ScenarioHolder();

    public static ScenarioHolder get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ScenarioBase getScenarioOfCurrentThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScenarioOfCurrentThread(ScenarioBase scenarioBase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeScenarioOfCurrentThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
