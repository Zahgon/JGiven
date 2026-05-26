package com.tngtech.jgiven.impl;

import com.tngtech.jgiven.impl.intercept.StageInterceptorInternal;
import com.tngtech.jgiven.impl.intercept.StepInterceptor;

public class DefaultStageCreator implements StageCreator {

    private final StageClassCreator stageClassCreator;

    public DefaultStageCreator(StageClassCreator stageClassCreator) {
        this.stageClassCreator = stageClassCreator;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T createStage(Class<T> stageClass, StepInterceptor stepInterceptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> void setStepInterceptor(T result, StepInterceptor stepInterceptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
