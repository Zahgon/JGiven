package com.tngtech.jgiven.report.config;

/**
 * An easier interface to instantiate {@link CommandLineOption} for use in {@link ConfigOption}
 */
public class CommandLineOptionBuilder {

    private CommandLineOption clo;

    public CommandLineOptionBuilder(String longPrefix) {
        clo = new CommandLineOption();
        clo.setLongPrefix(longPrefix);
    }

    public CommandLineOptionBuilder setArgumentDelimiter(String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandLineOptionBuilder setShortPrefix(String shortPrefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandLineOptionBuilder setVisualPlaceholder(String placeholder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandLineOption build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
