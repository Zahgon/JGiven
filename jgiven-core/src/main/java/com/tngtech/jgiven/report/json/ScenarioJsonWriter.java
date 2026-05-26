package com.tngtech.jgiven.report.json;

import com.google.common.base.Charsets;
import com.google.common.io.Files;
import com.google.gson.GsonBuilder;
import com.tngtech.jgiven.report.model.ReportModel;
import java.io.File;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ScenarioJsonWriter {

    private static final Logger log = LoggerFactory.getLogger(ScenarioJsonWriter.class);

    private final ReportModel model;

    public ScenarioJsonWriter(ReportModel model) {
        this.model = model;
    }

    public void write(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
