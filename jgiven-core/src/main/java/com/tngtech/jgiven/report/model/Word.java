package com.tngtech.jgiven.report.model;

import com.google.common.base.Objects;

/**
 * Represents a part of a step.
 */
public class Word {

    /**
     * The string representation of this word formatted with the default string formatter.
     */
    private String value;

    /**
     * Whether this word is an introduction word.
     * <p>
     * Typical English introduction words are given, when, then, and, but
     * <p>
     * Is {@code null} if false to avoid unneeded entries in the JSON model
     * </p>
     */
    private Boolean isIntroWord;

    /**
     * Is set when this word is an argument, is <code>null</code> otherwise.
     */
    private ArgumentInfo argumentInfo;

    /**
     * Whether this word does not appear in all cases of the scenario.
     * This is can be used to highlight this word in the report.
     * <p>
     * Is {@code null} if false to avoid unneeded entries in the JSON model
     * </p>
     */
    private Boolean isDifferent;

    public Word() {
    }

    public Word(String value) {
        this.setValue(value);
    }

    public Word(String value, boolean isIntroWord) {
        this.setValue(value);
        this.setIntroWord(isIntroWord);
    }

    public static Word argWord(String argumentName, String value, String formattedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Word argWord(String argumentName, String value, DataTable dataTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormattedValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Word introWord(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void appendWord(CharSequence word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPrefix(CharSequence prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSuffix(CharSequence suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isArg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArgumentInfo getArgumentInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIntroWord() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIntroWord(boolean isIntroWord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIsDifferent(boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDifferent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDataTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
