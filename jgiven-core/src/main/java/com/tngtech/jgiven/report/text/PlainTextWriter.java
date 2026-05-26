package com.tngtech.jgiven.report.text;

import java.io.PrintWriter;
import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.Ansi.Attribute;
import org.fusesource.jansi.Ansi.Color;
import com.tngtech.jgiven.report.model.ReportModelVisitor;

public class PlainTextWriter extends ReportModelVisitor {

    protected final PrintWriter writer;

    protected final boolean withColor;

    public PlainTextWriter(PrintWriter printWriter, boolean withColor) {
        this.writer = printWriter;
        this.withColor = withColor;
    }

    void println(Color color, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String withColor(Color color, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String gray(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String green(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String boldGray(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String boldRed(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String bold(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String withColor(Color color, Attribute attribute, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String withColor(Color color, boolean bright, Attribute attribute, String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
