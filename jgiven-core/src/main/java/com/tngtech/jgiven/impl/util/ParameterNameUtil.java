package com.tngtech.jgiven.impl.util;

import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.thoughtworks.paranamer.BytecodeReadingParanamer;
import com.thoughtworks.paranamer.Paranamer;
import com.tngtech.jgiven.report.model.NamedArgument;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.lang.reflect.Executable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static java.lang.String.format;

public class ParameterNameUtil {

    private static final Logger log = LoggerFactory.getLogger(ParameterNameUtil.class);

    private static final Paranamer PARANAMER = new BytecodeReadingParanamer();

    /**
     * @throws NullPointerException iif {@code constructorOrMethod} is {@code null}
     */
    public static List<NamedArgument> mapArgumentsWithParameterNames(Executable constructorOrMethod, List<Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<String> getParameterNamesUsingParanamer(Executable constructorOrMethod) {
        try {
            return Arrays.asList(PARANAMER.lookupParameterNames(constructorOrMethod));
        } catch (Exception e) {
            log.warn(format("Could not determine parameter names of constructor or method '%s'. " + "You should compile your source code with debug information.", constructorOrMethod), e);
        }
        return Collections.emptyList();
    }
}
