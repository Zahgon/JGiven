package com.tngtech.jgiven.junit;

import com.tngtech.jgiven.impl.ScenarioBase;

public class StandaloneScenarioRule extends JGivenMethodRule {

    public StandaloneScenarioRule() {
        super(new ScenarioBase());
    }

    public <T> T addStage(Class<T> stepsClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
