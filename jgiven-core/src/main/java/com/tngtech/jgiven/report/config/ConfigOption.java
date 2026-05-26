package com.tngtech.jgiven.report.config;

import com.tngtech.jgiven.report.config.converter.StringConverter;
import java.util.List;
import java.util.Map;

/**
 * Defines a configuration for the report which can be from the command line, property or the environment
 * Instantiated with {@link ConfigOptionBuilder}
 * For use in {@link com.tngtech.jgiven.report.AbstractReportConfig#additionalConfigOptions(List)} and the generated object map in {@link com.tngtech.jgiven.report.AbstractReportConfig#AbstractReportConfig(String...)}
 */
public class ConfigOption {

    private String longName;

    private String shortName;

    private CommandLineOption commandLineOption;

    private String propertyString;

    private String envString;

    private String description;

    private boolean optional = false;

    private boolean hasArgument = false;

    private boolean hasDefault = false;

    private Object value;

    private StringConverter converter;

    public String getLongName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLongName(String longName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getShortName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setShortName(String shortName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandLineOption getCommandLineOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommandLineOption(CommandLineOption commandLineOption) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPropertyString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPropertyString(String propertyString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnvString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEnvString(String envString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOptional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOptional(boolean optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHasArgument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHasArgument(boolean hasArgument) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHasDefault(boolean hasDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StringConverter getConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConverter(StringConverter converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object toObject(String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getEnhancedDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
