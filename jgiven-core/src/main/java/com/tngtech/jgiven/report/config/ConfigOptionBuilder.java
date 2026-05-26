package com.tngtech.jgiven.report.config;

import com.tngtech.jgiven.report.config.converter.StringConverter;

/**
 * An easier interface to create {@link ConfigOption} for use with {@link com.tngtech.jgiven.report.AbstractReportGenerator}
 */
public class ConfigOptionBuilder {

    private ConfigOption co;

    public ConfigOptionBuilder(String longName) {
        co = new ConfigOption();
        co.setLongName(longName);
    }

    public ConfigOptionBuilder setShortName(String shortName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * if you want to parse an argument, you need a converter from String to Object
     *
     * @param commandLineOption specification of the command line options
     * @param converter how to convert your String value to a castable Object
     */
    public ConfigOptionBuilder setCommandLineOptionWithArgument(CommandLineOption commandLineOption, StringConverter converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * if you don't have an argument, choose the value that is going to be inserted into the map instead
     *
     * @param commandLineOption specification of the command line options
     * @param value the value that is going to be inserted into the map instead of the argument
     */
    public ConfigOptionBuilder setCommandLineOptionWithoutArgument(CommandLineOption commandLineOption, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConfigOptionBuilder setPropertyString(String propertyString, StringConverter converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConfigOptionBuilder setEnvironmentString(String envString, StringConverter converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConfigOptionBuilder setDescription(String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * if the option is optional, you don't have to use it
     */
    public ConfigOptionBuilder setOptional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * if you have a default, it's automatically optional
     */
    public ConfigOptionBuilder setDefaultWith(Object defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * if you want to convert some string to an object, you have an argument to parse
     */
    public ConfigOptionBuilder setStringConverter(StringConverter converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConfigOption build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
