package com.tngtech.jgiven.report.model;

import com.google.common.base.Objects;

public class NamedArgument {

    public final String name;

    public final Object value;

    public NamedArgument(String name, Object value) {
        this.name = name;
        this.value = value;
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
