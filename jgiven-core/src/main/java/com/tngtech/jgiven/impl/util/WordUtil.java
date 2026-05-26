package com.tngtech.jgiven.impl.util;

import com.google.common.base.*;
import com.google.common.collect.FluentIterable;

public final class WordUtil {

    private WordUtil() {
    }

    /**
     * Returns the given text with the first letter in upper case.
     *
     * <h2>Examples:</h2>
     * <pre>
     * capitalize("hi") == "Hi"
     * capitalize("Hi") == "Hi"
     * capitalize("hi there") == "hi there"
     * capitalize("") == ""
     * capitalize(null) == null
     * </pre>
     * @param text the text to capitalize
     * @return text with the first letter in upper case
     */
    public static String capitalize(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String lowerCaseFirstChar(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String camelCase(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Function<String, String> capitalize() {
        return new Function<String, String>() {

            @Override
            public String apply(String arg) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    public static String splitCamelCaseToReadableText(String camelCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String camelCaseToCapitalizedReadableText(String camelCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String camelCaseToReadableText(String camelCase) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fromSnakeCase(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAllUpperCase(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
