package com.tngtech.jgiven.report.config;

import java.util.List;

/**
 *  Defines a command line interface for use in {@link ConfigOption} with automatic help description generation used by {@link ConfigOptionParser#printUsageAndExit(List)}
 *  Instantiation through {@link CommandLineOptionBuilder}
 */
public class CommandLineOption {

    private String delimiter;

    private boolean hasShortFlag = false;

    private String shortPrefix;

    private String longPrefix;

    private String placeholder;

    private boolean hasArgument = false;

    public void setArgumentDelimiter(String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDelimiter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasShortFlag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShortPrefix(String shortPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLongPrefix(String longPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasArgument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getShortFlag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLongFlag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPlaceholder(String placeholder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPlaceholder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String showFlagInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
