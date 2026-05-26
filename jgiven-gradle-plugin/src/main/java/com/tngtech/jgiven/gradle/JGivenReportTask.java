package com.tngtech.jgiven.gradle;

import com.tngtech.jgiven.gradle.internal.JGivenReportsContainerImpl;
import com.tngtech.jgiven.report.AbstractReportGenerator;
import groovy.lang.Closure;
import java.io.File;
import javax.inject.Inject;
import org.gradle.api.Action;
import org.gradle.api.DefaultTask;
import org.gradle.api.NonNullApi;
import org.gradle.api.file.DirectoryProperty;
import org.gradle.api.model.ObjectFactory;
import org.gradle.api.reporting.Reporting;
import org.gradle.api.tasks.CacheableTask;
import org.gradle.api.tasks.InputDirectory;
import org.gradle.api.tasks.Nested;
import org.gradle.api.tasks.PathSensitive;
import org.gradle.api.tasks.PathSensitivity;
import org.gradle.api.tasks.SkipWhenEmpty;
import org.gradle.api.tasks.TaskAction;
import org.gradle.internal.reflect.Instantiator;

@CacheableTask
@NonNullApi
public abstract class JGivenReportTask extends DefaultTask implements Reporting<JGivenReportsContainer> {

    private final JGivenReportsContainer reports;

    public JGivenReportTask() {
        reports = getObjects().newInstance(JGivenReportsContainerImpl.class, this);
    }

    @Inject
    protected abstract ObjectFactory getObjects();

    @InputDirectory
    @SkipWhenEmpty
    @PathSensitive(PathSensitivity.NONE)
    public abstract DirectoryProperty getResults();

    @TaskAction
    public void generate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void generateReport(JGivenReport report) {
        AbstractReportGenerator generator = report.createGenerator();
        generator.config.setSourceDir(getResults().get().getAsFile());
        generator.loadReportModel();
        try {
            generator.generate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Nested
    @Override
    public JGivenReportsContainer getReports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JGivenReportsContainer reports(Closure closure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JGivenReportsContainer reports(Action<? super JGivenReportsContainer> configureAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
