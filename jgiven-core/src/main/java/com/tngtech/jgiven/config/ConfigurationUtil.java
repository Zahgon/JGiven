package com.tngtech.jgiven.config;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.tngtech.jgiven.annotation.JGivenConfiguration;
import com.tngtech.jgiven.impl.util.ReflectionUtil;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

public class ConfigurationUtil {

    private static final LoadingCache<Class<?>, AbstractJGivenConfiguration> configurations = CacheBuilder.newBuilder().build(new CacheLoader<Class<?>, AbstractJGivenConfiguration>() {

        @Override
        public AbstractJGivenConfiguration load(Class<?> key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    });

    @SuppressWarnings({ "unchecked" })
    public static <A extends AbstractJGivenConfiguration> AbstractJGivenConfiguration getConfiguration(Class<?> testClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
