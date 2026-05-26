package com.tngtech.jgiven.impl.intercept;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;
import com.tngtech.jgiven.attachment.Attachment;
import com.tngtech.jgiven.report.model.InvocationMode;
import com.tngtech.jgiven.report.model.NamedArgument;

public class NoOpScenarioListener implements ScenarioListener {

    @Override
    public void scenarioFailed(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void scenarioAborted(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void scenarioStarted(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void scenarioStarted(Class<?> testClass, Method method, List<NamedArgument> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stepMethodInvoked(Method method, List<NamedArgument> arguments, InvocationMode mode, boolean hasNestedSteps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void introWordAdded(String introWord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stepCommentUpdated(String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stepMethodFailed(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stepMethodAborted(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stepMethodFinished(long durationInNanos, boolean hasNestedSteps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void scenarioFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void attachmentAdded(Attachment attachment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void extendedDescriptionUpdated(String extendedDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stepNameUpdated(String newStepName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void sectionAdded(String sectionTitle) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void tagAdded(Class<? extends Annotation> annotationClass, String... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
