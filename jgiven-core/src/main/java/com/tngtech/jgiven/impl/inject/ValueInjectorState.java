package com.tngtech.jgiven.impl.inject;

import java.util.Map;
import com.google.common.collect.Maps;

/**
 * Holds values based on their type or name.
 */
public class ValueInjectorState {

    private final Map<Class<?>, Object> valuesByType = Maps.newHashMap();

    private final Map<String, Object> valuesByName = Maps.newHashMap();

    public void updateValueByName(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateValueByType(Class<?> type, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValueByType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getValueByName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
