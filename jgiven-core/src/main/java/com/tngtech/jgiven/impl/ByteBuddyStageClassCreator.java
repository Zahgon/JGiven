package com.tngtech.jgiven.impl;

import static net.bytebuddy.matcher.ElementMatchers.named;
import static net.bytebuddy.matcher.ElementMatchers.not;
import com.tngtech.jgiven.impl.intercept.ByteBuddyMethodInterceptor;
import com.tngtech.jgiven.impl.intercept.StageInterceptorInternal;
import com.tngtech.jgiven.impl.intercept.StepInterceptor;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.MethodDelegation;
import net.bytebuddy.implementation.bind.annotation.FieldProxy;
import net.bytebuddy.matcher.ElementMatchers;

public class ByteBuddyStageClassCreator implements StageClassCreator {

    public static final String INTERCEPTOR_FIELD_NAME = "__jgiven_stepInterceptor";

    public static final String SETTER_NAME = "__jgiven_setStepInterceptor";

    public interface StepInterceptorGetterSetter {

        Object getValue();

        void setValue(Object value);
    }

    public static class StepInterceptorSetter {

        public void interceptSetter(StepInterceptor interceptor, @FieldProxy(INTERCEPTOR_FIELD_NAME) StepInterceptorGetterSetter stepInterceptorSetter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public <T> Class<? extends T> createStageClass(Class<T> stageClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClassLoadingStrategy getClassLoadingStrategy(Class<?> stageClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ClassLoader getClassLoader(Class<?> stageClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
