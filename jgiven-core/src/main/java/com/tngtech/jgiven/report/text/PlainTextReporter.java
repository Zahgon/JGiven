package com.tngtech.jgiven.report.text;

import com.tngtech.jgiven.config.ConfigValue;
import com.tngtech.jgiven.impl.Config;
import com.tngtech.jgiven.impl.util.PrintWriterUtil;
import com.tngtech.jgiven.impl.util.ResourceUtil;
import com.tngtech.jgiven.report.model.ReportModel;
import com.tngtech.jgiven.report.model.ScenarioModel;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;

/**
 * Generates a plain text report to a PrintStream.
 */
public class PlainTextReporter extends PlainTextWriter {

    private static final ConfigValue COLOR_CONFIG = Config.config().textColorEnabled();

    public static String toString(ScenarioModel scenarioModel) throws UnsupportedEncodingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(ReportModel model) throws UnsupportedEncodingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PlainTextReporter() {
        this(COLOR_CONFIG);
    }

    public PlainTextReporter(ConfigValue colorConfig) {
        this(PrintWriterUtil.getPrintWriter(System.out, colorConfig), colorConfig);
    }

    public PlainTextReporter(PrintWriter printWriter, ConfigValue colorConfig) {
        super(printWriter, colorConfig != ConfigValue.FALSE);
    }

    public PlainTextReporter write(ReportModel model) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ReportModel multiScenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visit(ScenarioModel scenarioModel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
