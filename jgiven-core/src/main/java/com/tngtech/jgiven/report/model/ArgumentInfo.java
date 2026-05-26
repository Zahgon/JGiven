package com.tngtech.jgiven.report.model;

import com.google.common.base.Objects;

public class ArgumentInfo {

    /**
     * In case this word can be replaced by a parameter name,
     * e.g. for data tables, this value is set, otherwise it is {@code null}.
     * The parameter name is in general taken from scenario parameters.
     * In case of a derived parameter the parameter name is actually equal to the
     * argumentName.
     */
    private String parameterName;

    /**
     * The name of the argument as declared in the step method.
     * Should never be {@code null}.
     */
    private String argumentName;

    /**
     * The value of the argument after formatting has been applied.
     * Can be {@code null}
     */
    private String formattedValue;

    /**
     * Is set when the value of the argument is a data table value,
     * otherwise is {@code null}
     */
    private DataTable dataTable;

    public void setParameterName(String parameterName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @throws NullPointerException in case their is no parameter name
     * @return the parameter name if there is one
     */
    public String getParameterName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return whether this is argument is a parameter or not
     */
    public boolean isParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArgumentName(String argumentName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getArgumentName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormattedValue(String formattedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormattedValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDataTable(DataTable dataTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DataTable getDataTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDataTable() {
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
}
