package com.tngtech.jgiven.impl.inject;

import static java.util.stream.Collectors.toList;
import com.google.common.collect.Maps;
import com.tngtech.jgiven.annotation.ExpectedScenarioState;
import com.tngtech.jgiven.annotation.ProvidedScenarioState;
import com.tngtech.jgiven.annotation.ScenarioState;
import com.tngtech.jgiven.annotation.ScenarioState.Resolution;
import com.tngtech.jgiven.exception.AmbiguousResolutionException;
import com.tngtech.jgiven.exception.JGivenInjectionException;
import com.tngtech.jgiven.exception.JGivenMissingGuaranteedScenarioStateException;
import com.tngtech.jgiven.exception.JGivenMissingRequiredScenarioStateException;
import com.tngtech.jgiven.impl.util.FieldCache;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Used by Scenario to inject and read values from objects.
 */
public class ValueInjector {

    private static final Logger log = LoggerFactory.getLogger(ValueInjector.class);

    /**
     * Caches all classes that have been already validated for ambiguous resolution.
     * This avoids duplicate validations of the same class.
     */
    private static final ConcurrentHashMap<Class<?>, Boolean> validatedClasses = new ConcurrentHashMap<>();

    private final ValueInjectorState state = new ValueInjectorState();

    /**
     * @throws AmbiguousResolutionException when multiple fields with the same resolution exist in the given object
     */
    @SuppressWarnings("unchecked")
    public void validateFields(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<ScenarioStateField> getScenarioFields(Object object) {
        @SuppressWarnings("unchecked")
        List<Field> scenarioFields = FieldCache.get(object.getClass()).getFieldsWithAnnotation(ScenarioState.class, ProvidedScenarioState.class, ExpectedScenarioState.class);
        return scenarioFields.stream().map(ScenarioStateField.fromField).collect(toList());
    }

    /**
     * @throws JGivenMissingGuaranteedScenarioStateException in case a field is guaranteed
     *                                                     and is not initialized by the finishing stage
     */
    @SuppressWarnings("unchecked")
    public void readValues(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @throws JGivenMissingRequiredScenarioStateException in case a field requires
     *                                                     a value and the value is not present
     */
    @SuppressWarnings("unchecked")
    public void updateValues(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> void injectValueByType(Class<T> clazz, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> void injectValueByName(String name, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateValue(ScenarioStateField field, Object value) {
        if (field.getResolution() == Resolution.NAME) {
            state.updateValueByName(field.getField().getName(), value);
        } else {
            state.updateValueByType(field.getField().getType(), value);
        }
    }

    private Object getValue(ScenarioStateField field) {
        if (field.getResolution() == Resolution.NAME) {
            return state.getValueByName(field.getField().getName());
        }
        return state.getValueByType(field.getField().getType());
    }

    private void checkGuaranteedStatesAreInitialized(Object instance) {
        for (Field field : FieldCache.get(instance.getClass()).getFieldsWithAnnotation(ProvidedScenarioState.class, ScenarioState.class)) {
            if (field.isAnnotationPresent(ProvidedScenarioState.class)) {
                if (field.getAnnotation(ProvidedScenarioState.class).guaranteed()) {
                    checkInitialized(instance, field);
                }
            }
            if (field.isAnnotationPresent(ScenarioState.class)) {
                if (field.getAnnotation(ScenarioState.class).guaranteed()) {
                    checkInitialized(instance, field);
                }
            }
        }
    }

    private void checkInitialized(Object instance, Field field) {
        Object value = null;
        try {
            value = field.get(instance);
        } catch (IllegalAccessException e) {
            throw new JGivenInjectionException("The guaranteed field inside the scenario state cannot be accessed", e);
        }
        if (value == null) {
            throw new JGivenMissingGuaranteedScenarioStateException(field);
        }
    }
}
