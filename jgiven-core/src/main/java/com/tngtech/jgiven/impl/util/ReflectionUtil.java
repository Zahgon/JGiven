package com.tngtech.jgiven.impl.util;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.google.common.primitives.Primitives;
import com.tngtech.jgiven.exception.JGivenExecutionException;
import com.tngtech.jgiven.exception.JGivenInjectionException;
import com.tngtech.jgiven.exception.JGivenUserException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import static java.lang.String.format;

public class ReflectionUtil {

    private static final Logger log = LoggerFactory.getLogger(ReflectionUtil.class);

    /**
     * Iterates over all fields of the given class and all its super classes
     * and calls action.act() for the fields that are annotated with the given annotation.
     */
    public static void forEachField(final Object object, Class<?> clazz, final FieldPredicate predicate, final FieldAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Iterates over all methods of the given class and all its super classes
     * and calls action.act() for the methods that are annotated with the given annotation.
     */
    public static void forEachMethod(final Object object, Class<?> clazz, final Class<? extends Annotation> annotation, final MethodAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Iterates over all super classes of the given class (including the class itself)
     * and calls action.act() for these classes.
     */
    public static void forEachSuperClass(Class<?> clazz, ClassAction action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static FieldPredicate hasAtLeastOneAnnotation(final Class<? extends Annotation>... annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldPredicate allFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldPredicate nonStaticField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasConstructor(Class<?> type, Class<?>... parameterTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface FieldPredicate {

        boolean isTrue(Field field) throws Exception;
    }

    public interface ClassAction {

        void act(Class<?> clazz) throws Exception;
    }

    public interface FieldAction {

        void act(Object object, Field field) throws Exception;
    }

    public interface MethodAction {

        void act(Object object, Method method) throws Exception;
    }

    public static Optional<Method> findMethodTransitively(Class<?> clazz, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T newInstance(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T newInstance(Class<T> type, Class<?>[] parameterTypes, Object... parameterValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void invokeMethod(Object object, Method method, String errorDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a {@link List} of objects reflecting all the non-static field values declared by the class or interface
     * represented by the given {@link Class} object and defined by the given {@link Object}. This includes
     * {@code public}, {@code protected}, default (package) access, and {@code private} fields, but excludes inherited
     * fields. The elements in the {@link List} returned are not sorted and are not in any particular order. This method
     * returns an empty {@link List} if the class or interface declares no fields, or if the given {@link Class} object
     * represents a primitive type, an array class, or void.
     *
     * @param clazz            class or interface declaring fields
     * @param target           instance of given {@code clazz} from which field values should be retrieved
     * @param errorDescription customizable part of logged error message
     * @return a {@link List} containing all the found field values (never {@code null})
     */
    public static List<Object> getAllNonStaticFieldValuesFrom(final Class<?> clazz, final Object target, final String errorDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Function<Field, Object> getFieldValueFunction(final Object target, final String errorDescription) {
        return field -> getFieldValueOrNull(field, target, errorDescription);
    }

    public static Object getFieldValueOrNull(String fieldName, Object target, String errorDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object getFieldValueOrNull(Field field, Object target, String errorDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Field> getAllNonStaticFields(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Object> getAllFieldValues(Object target, Iterable<Field> fields, String errorDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> getAllFieldNames(Iterable<Field> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setField(Field field, Object object, Object value, String errorDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void makeAccessible(AccessibleObject object, String errorDescription) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toReadableString(AccessibleObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Method> getNonStaticMethod(Method[] declaredMethods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
