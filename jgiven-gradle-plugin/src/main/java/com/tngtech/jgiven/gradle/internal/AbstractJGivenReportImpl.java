package com.tngtech.jgiven.gradle.internal;

import com.google.common.base.Preconditions;
import com.tngtech.jgiven.gradle.JGivenReport;
import com.tngtech.jgiven.report.AbstractReportConfig;
import com.tngtech.jgiven.report.AbstractReportGenerator;
import com.tngtech.jgiven.report.ReportGenerator;
import com.tngtech.jgiven.report.asciidoc.AsciiDocReportConfig;
import com.tngtech.jgiven.report.asciidoc.AsciiDocReportGenerator;
import com.tngtech.jgiven.report.html5.Html5ReportConfig;
import com.tngtech.jgiven.report.html5.Html5ReportGenerator;
import com.tngtech.jgiven.report.text.PlainTextReportConfig;
import com.tngtech.jgiven.report.text.PlainTextReportGenerator;
import groovy.lang.Closure;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.io.File;
import org.gradle.api.NonNullApi;
import org.gradle.api.Task;
import org.gradle.api.file.DirectoryProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.reporting.Report;
import org.gradle.api.tasks.Internal;
import org.gradle.util.internal.ConfigureUtil;

@NonNullApi
public abstract class AbstractJGivenReportImpl implements JGivenReport {

    private File customCssFile;

    private File customJsFile;

    private String title;

    private boolean excludeEmptyScenarios = false;

    private boolean thumbnailsAreShown = true;

    private final String taskPath;

    private final String name;

    private final String relativeEntryPath;

    public AbstractJGivenReportImpl(String name, Task task, String relativeEntryPath) {
        Preconditions.checkNotNull(name);
        this.name = name;
        this.taskPath = task.getPath();
        this.relativeEntryPath = relativeEntryPath;
        this.getRequired().convention(false);
    }

    @Override
    public AbstractReportGenerator createGenerator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Internal
    public abstract ReportGenerator.Format getFormat();

    @Override
    @Nullable
    public File getCustomCssFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCustomCssFile(File customCssFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public File getCustomJsFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCustomJsFile(File customJsFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isExcludeEmptyScenarios() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setExcludeEmptyScenarios(boolean excludeEmptyScenarios) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isThumbnailsAreShown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setThumbnailsAreShown(boolean thumbnailsAreShown) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public File getEntryPoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public String getDisplayName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nonnull
    public abstract Property<Boolean> getRequired();

    @Override
    @Nonnull
    public abstract DirectoryProperty getOutputLocation();

    @Override
    @Nonnull
    public Report.OutputType getOutputType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Report configure(Closure configure) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
