package com.tngtech.jgiven.report.model;

import java.io.File;

public class ReportModelFile {

    private final File file;

    private final ReportModel model;

    public ReportModelFile(final File file, final ReportModel model) {
        this.file = file;
        this.model = model;
    }

    public File file() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReportModel model() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
